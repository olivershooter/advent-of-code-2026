package aoc.day01

import aoc.Day

object Day01 : Day {

   override fun part1(input: String): Any {
      val numbers = readNumbers(input)

      val topThreeNumbers =
              numbers
                      .groupingBy { it }
                      .eachCount()
                      .entries
                      .sortedByDescending { it.value }
                      .take(3)
                      .map { it.key }

      println(topThreeNumbers)

      val final = topThreeNumbers.reduce { acc, i -> acc * i }

      return final
   }

   override fun part2(input: String): Any {
      val numbers = readNumbers(input)

      val bottomThreeNumbers =
              numbers.groupingBy { it }.eachCount().entries.sortedBy { it.value }.take(3).map {
                 it.key
              }

      println(bottomThreeNumbers)

      val final = bottomThreeNumbers.reduce { acc, i -> acc * i }

      return final
   }

   fun readNumbers(input: String): List<Int> =
           input.lines().filter { it.isNotBlank() }.map { it.trim().toInt() }
}
