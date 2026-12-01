#!/usr/bin/env bash
# Scaffold a new day: ./newday.sh 2
set -e
[[ $# == 1 ]] || { echo "Usage: newday.sh <day>"; exit 1; }
DD=$(printf %02d "$1")

mkdir -p "src/main/kotlin/aoc/day$DD" "src/test/kotlin/aoc/day$DD" "src/main/resources/day$DD"
touch "src/main/resources/day$DD/input.txt"

SRC="src/main/kotlin/aoc/day$DD/Day$DD.kt"
[[ -e $SRC ]] || cat >"$SRC" <<KT
package aoc.day$DD

import aoc.Day

object Day$DD : Day {
    override fun part1(input: String): Any = TODO()

    override fun part2(input: String): Any = TODO()
}
KT

TEST="src/test/kotlin/aoc/day$DD/Day${DD}Test.kt"
[[ -e $TEST ]] || cat >"$TEST" <<KT
package aoc.day$DD

import kotlin.test.Test
import kotlin.test.assertEquals

class Day${DD}Test {
    private val sample = """
    """.trimIndent()

    @Test
    fun part1Sample() = assertEquals(TODO(), Day$DD.part1(sample))
}
KT
echo "Created day $DD. Paste your input into src/main/resources/day$DD/input.txt"
