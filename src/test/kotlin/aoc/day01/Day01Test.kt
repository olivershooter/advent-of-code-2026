package aoc.day01

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    private val sample = "57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76".replace(' ', '\n')

    @Test
    fun part1Sample() = assertEquals(186276, Day01.part1(sample))

    @Test
    fun part2Sample() = assertEquals(193050, Day01.part2(sample))
}
