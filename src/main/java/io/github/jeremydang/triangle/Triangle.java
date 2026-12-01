package io.github.jeremydang.triangle;

public record Triangle(int sideA, int sideB, int sideC) {

    public TriangleType type() {
        throw new UnsupportedOperationException();
    }
}
