package io.github.jeremydang.triangle.cli;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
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
        "007, 4, 5",
        "٣, ٤, ٥"
    })
    void acceptsSignLeadingZerosAndNonAsciiDigits(String sideA, String sideB, String sideC) {
        RunResult result = run(sideA, sideB, sideC);

        assertEquals(0, result.exitCode());
        assertEquals("Scalene" + System.lineSeparator(), result.standardOutput());
        assertEquals("", result.standardError());
    }

    @ParameterizedTest
    @CsvSource({
        "1, 2, 3",
        "0, 3, 3"
    })
    void rejectsInvalidSideLengths(String sideA, String sideB, String sideC) {
        RunResult result = run(sideA, sideB, sideC);

        assertEquals(1, result.exitCode());
        assertEquals("", result.standardOutput());
        assertFalse(result.standardError().isEmpty());
    }

    @ParameterizedTest
    @CsvSource({
        "abc",
        "2.5",
        "'3,5'",
        "NaN",
        "''",
        "' 3'",
        "2147483648"
    })
    void rejectsArgumentThatIsNotAWholeNumber(String argument) {
        RunResult result = run(argument, "3", "3");

        assertEquals(1, result.exitCode());
        assertEquals("", result.standardOutput());
        assertFalse(result.standardError().isEmpty());
        assertTrue(result.standardError().contains(argument), result.standardError());
    }

    @ParameterizedTest
    @CsvSource({"0", "2", "4"})
    void printsUsageForWrongNumberOfArguments(int argumentCount) {
        RunResult result = run(Collections.nCopies(argumentCount, "3").toArray(String[]::new));

        assertEquals(2, result.exitCode());
        assertEquals("", result.standardOutput());
        assertTrue(result.standardError().contains("Usage"), result.standardError());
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
