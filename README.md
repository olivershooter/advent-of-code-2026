# Advent of Code 2026

Solutions to [Advent of Code 2026](https://adventofcode.com/2026) in Kotlin.

Project structure helped with from Claude - the (poor) answers are mine...

## Run

```sh
./gradlew run --args="1 2"   # day 1, part 2 (part defaults to 1)
./gradlew test
```

Each day lives in `src/main/kotlin/aoc/dayNN/DayNN.kt` as an `object` implementing `Day`,
reading its input from `src/main/resources/dayNN/input.txt` (git-ignored).

## New day

```sh
./newday.sh 2
```
