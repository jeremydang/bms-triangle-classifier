# Triangle Classifier

A command-line application that classifies a triangle as equilateral, isosceles or scalene from its three side lengths.

## Requirements

JDK 21 or later. The Gradle wrapper is included, so a separate Gradle installation is not needed.

## Build

```
./gradlew build
```

The build runs the tests and creates `build/libs/triangle-classifier.jar`.

## Run

```
java -jar build/libs/triangle-classifier.jar <side1> <side2> <side3>
```

Examples:

```
$ java -jar build/libs/triangle-classifier.jar 3 4 5
Scalene
$ java -jar build/libs/triangle-classifier.jar 5 3 3
Isosceles
$ java -jar build/libs/triangle-classifier.jar 3 3 3
Equilateral
$ java -jar build/libs/triangle-classifier.jar 1 2 3
Side lengths 1, 2, 3 do not form a triangle.
```

## Assumptions

- Side lengths are whole numbers from 1 to 2,147,483,647. The requirements do not ask for decimal values, so integers are chosen for simplicity.
  - If decimal support is required, the choice is between `BigDecimal` and `double`. With `double`, `0.1 + 0.2` is greater than `0.3`, so the flat triangle `0.1 0.2 0.3` passes as a real triangle. Hence, `BigDecimal` should be favored for accuracy, as the cost is small.
- The application accepts only the ASCII digits `0`–`9`, with an optional leading `+` or `-` sign and optional leading zeros. So `+3` and `007` are valid. Digits from other scripts, such as `٣`, are rejected.
- A flat triangle, where the two shorter sides add up to the longest side (for example `1 2 3`), has no area. The application rejects it.
- "Isosceles" means exactly two equal sides. An equilateral triangle prints "Equilateral" only.
- The input comes from command-line arguments.

## Exit codes

| Case | stdout | stderr | Exit code |
|---|---|---|---|
| Valid triangle | The result | Nothing | `0` |
| Not exactly three arguments | Nothing | Usage message | `2` |
| An argument is not a whole number in the `int` range | Nothing | Error message | `1` |
| A side is 0 or negative | Nothing | Error message | `1` |
| The sides do not form a triangle | Nothing | Error message | `1` |

## Development

Run the tests:

```
./gradlew test
```

The test report is in `build/reports/tests/test/index.html`.
