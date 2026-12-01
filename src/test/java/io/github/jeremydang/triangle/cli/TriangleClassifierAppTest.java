package io.github.jeremydang.triangle.cli;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;
import java.util.Collections;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TriangleClassifierAppTest {

    @ParameterizedTest
    @CsvSource({
        "3, 4, 5, Scalene",
        "3, 3, 3, Equilateral",
        "3, 3, 5, Isosceles"
    })
    void printsTypeOfValidTriangle(String sideA, String sideB, String sideC, String expected) {
        RunResult result = run(sideA, sideB, sideC);

        assertEquals(0, result.exitCode());
        assertEquals(expected + System.lineSeparator(), result.standardOutput());
        assertEquals("", result.standardError());
    }

    @ParameterizedTest
    @CsvSource({
        "+3, 4, 5",
        "007, 4, 5"
    })
    void acceptsSignAndLeadingZeros(String sideA, String sideB, String sideC) {
        RunResult result = run(sideA, sideB, sideC);

        assertEquals(0, result.exitCode());
        assertEquals("Scalene" + System.lineSeparator(), result.standardOutput());
        assertEquals("", result.standardError());
    }

    @ParameterizedTest
    @CsvSource({
        "1, 2, 3, 'Side lengths 1, 2, 3 do not form a triangle.'",
        "0, 3, 3, 'Side lengths must be positive: 0, 3, 3.'",
        "-1, 2, 2, 'Side lengths must be positive: -1, 2, 2.'"
    })
    void rejectsInvalidSideLengths(String sideA, String sideB, String sideC, String expectedMessage) {
        RunResult result = run(sideA, sideB, sideC);

        assertEquals(1, result.exitCode());
        assertEquals("", result.standardOutput());
        assertEquals(expectedMessage + System.lineSeparator(), result.standardError());
    }

    @ParameterizedTest
    @CsvSource({
        "abc",
        "2.5",
        "'3,5'",
        "NaN",
        "''",
        "' 3'",
        "٣",
        "３",
        "2147483648"
    })
    void rejectsArgumentThatIsNotAWholeNumber(String argument) {
        RunResult result = run(argument, "3", "3");

        assertEquals(1, result.exitCode());
        assertEquals("", result.standardOutput());
        assertEquals("Invalid side length \"" + argument + "\": expected a whole number from 1 to 2147483647."
                + System.lineSeparator(), result.standardError());
    }

    @ParameterizedTest
    @CsvSource({"0", "2", "4"})
    void printsUsageForWrongNumberOfArguments(int argumentCount) {
        RunResult result = run(Collections.nCopies(argumentCount, "3").toArray(String[]::new));

        assertEquals(2, result.exitCode());
        assertEquals("", result.standardOutput());
        assertEquals("Usage: java -jar triangle-classifier.jar <side1> <side2> <side3>" + System.lineSeparator(),
                result.standardError());
    }

    @ParameterizedTest
    @CsvSource({
        "3, 4, 5, 0, Scalene, ''",
        "1, 2, 3, 1, '', 'Side lengths 1, 2, 3 do not form a triangle.'"
    })
    void mainPrintsToStandardStreamsAndExitsWithCode(
            String sideA, String sideB, String sideC,
            int expectedExitCode, String expectedOutputLine, String expectedErrorLine)
            throws IOException, InterruptedException {
        Process process = new ProcessBuilder(
                Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                "-cp", System.getProperty("java.class.path"),
                TriangleClassifierApp.class.getName(), sideA, sideB, sideC)
                .start();
        String standardOutput = new String(process.getInputStream().readAllBytes(), UTF_8);
        String standardError = new String(process.getErrorStream().readAllBytes(), UTF_8);

        assertEquals(expectedExitCode, process.waitFor());
        assertEquals(lineOrNothing(expectedOutputLine), standardOutput);
        assertEquals(lineOrNothing(expectedErrorLine), standardError);
    }

    private static String lineOrNothing(String line) {
        return line.isEmpty() ? "" : line + System.lineSeparator();
    }

    private static RunResult run(String... arguments) {
        ByteArrayOutputStream standardOutput = new ByteArrayOutputStream();
        ByteArrayOutputStream standardError = new ByteArrayOutputStream();
        int exitCode = TriangleClassifierApp.run(
                arguments,
                new PrintStream(standardOutput, true, UTF_8),
                new PrintStream(standardError, true, UTF_8));
        return new RunResult(exitCode, standardOutput.toString(UTF_8), standardError.toString(UTF_8));
    }

    private record RunResult(int exitCode, String standardOutput, String standardError) {
    }
}
