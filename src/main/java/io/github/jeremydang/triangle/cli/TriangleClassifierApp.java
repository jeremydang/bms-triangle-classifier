package io.github.jeremydang.triangle.cli;

import io.github.jeremydang.triangle.InvalidTriangleException;
import io.github.jeremydang.triangle.Triangle;
import java.io.PrintStream;

public final class TriangleClassifierApp {

    private static final int EXIT_SUCCESS = 0;
    private static final int EXIT_INVALID_SIDE_LENGTHS = 1;
    private static final int EXIT_USAGE_ERROR = 2;

    public static void main(String[] args) {
        System.exit(run(args, System.out, System.err));
    }

    static int run(String[] args, PrintStream out, PrintStream err) {
        if (args.length != 3) {
            err.println("Usage: java -jar triangle-classifier.jar <side1> <side2> <side3>");
            return EXIT_USAGE_ERROR;
        }
        try {
            Triangle triangle = new Triangle(parseSide(args[0]), parseSide(args[1]), parseSide(args[2]));
            out.println(triangle.type().label());
            return EXIT_SUCCESS;
        } catch (NumberFormatException | InvalidTriangleException exception) {
            err.println(exception.getMessage());
            return EXIT_INVALID_SIDE_LENGTHS;
        }
    }

    private static int parseSide(String argument) {
        try {
            return Integer.parseInt(argument);
        } catch (NumberFormatException exception) {
            throw new NumberFormatException("Invalid side length \"" + argument
                    + "\": expected a whole number from 1 to " + Integer.MAX_VALUE + ".");
        }
    }
}
