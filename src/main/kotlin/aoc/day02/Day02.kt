package aoc.day02

import aoc.Day

object Day02 : Day {

    override fun part1(input: String): Any {
        val order = "roygbv"

        val final =
                ("r" + input)
                        .zipWithNext { from, to ->
                            (order.indexOf(to) - order.indexOf(from) + 5).mod(6) + 1
                        }
                        .sum()

        return final
    }
    
    override fun part2(input: String): Any = TODO()
}
