package io.github.jeremydang.triangle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TriangleTest {

    @ParameterizedTest
    @CsvSource({
        "3, 3, 3, EQUILATERAL",
        "1, 1, 1, EQUILATERAL",
        "2147483647, 2147483647, 2147483647, EQUILATERAL",
        "3, 3, 5, ISOSCELES",
        "5, 3, 3, ISOSCELES",
        "3, 5, 3, ISOSCELES",
        "1, 2147483647, 2147483647, ISOSCELES",
        "3, 4, 5, SCALENE",
        "5, 4, 3, SCALENE"
    })
    void classifiesValidSides(int sideA, int sideB, int sideC, TriangleType expected) {
        assertEquals(expected, new Triangle(sideA, sideB, sideC).type());
    }

    @ParameterizedTest
    @CsvSource({
        "1, 2, 10",
        "10, 1, 2",
        "2, 10, 1"
    })
    void rejectsSidesThatDoNotFormATriangle(int sideA, int sideB, int sideC) {
        assertThrows(InvalidTriangleException.class, () -> new Triangle(sideA, sideB, sideC));
    }

    @ParameterizedTest
    @CsvSource({
        "1, 2, 3",
        "3, 1, 2",
        "2, 3, 1",
        "1, 1, 2"
    })
    void rejectsFlatTriangle(int sideA, int sideB, int sideC) {
        assertThrows(InvalidTriangleException.class, () -> new Triangle(sideA, sideB, sideC));
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0, 0",
        "0, 3, 3",
        "-1, 2, 2",
        "3, 3, -3",
        "-5, -5, -5"
    })
    void rejectsZeroOrNegativeSides(int sideA, int sideB, int sideC) {
        assertThrows(InvalidTriangleException.class, () -> new Triangle(sideA, sideB, sideC));
    }
}
