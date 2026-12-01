package io.github.jeremydang.triangle;

import java.util.Arrays;

public record Triangle(int sideA, int sideB, int sideC) {

    public Triangle {
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            throw new InvalidTriangleException(
                    "Side lengths must be positive: " + joinSides(sideA, sideB, sideC) + ".");
        }
        int[] sortedSides = {sideA, sideB, sideC};
        Arrays.sort(sortedSides);
        if ((long) sortedSides[0] + sortedSides[1] <= sortedSides[2]) {
            throw new InvalidTriangleException(
                    "Side lengths " + joinSides(sideA, sideB, sideC) + " do not form a triangle.");
        }
    }

    public TriangleType type() {
        if (sideA == sideB && sideB == sideC) {
            return TriangleType.EQUILATERAL;
        }
        if (sideA == sideB || sideB == sideC || sideA == sideC) {
            return TriangleType.ISOSCELES;
        }
        return TriangleType.SCALENE;
    }

    private static String joinSides(int sideA, int sideB, int sideC) {
        return sideA + ", " + sideB + ", " + sideC;
    }
}
