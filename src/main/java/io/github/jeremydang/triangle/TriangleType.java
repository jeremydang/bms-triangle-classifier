package io.github.jeremydang.triangle;

public enum TriangleType {
    EQUILATERAL("Equilateral"),
    ISOSCELES("Isosceles"),
    SCALENE("Scalene");

    private final String label;

    TriangleType(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
