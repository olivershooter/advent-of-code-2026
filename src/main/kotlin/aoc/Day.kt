package aoc

interface Day {
    fun part1(input: String): Any
    fun part2(input: String): Any
}

fun inputForDay(day: Int): String {
    val path = "day%02d/input.txt".format(day)
    return Day::class.java.getResource("/$path")?.readText()?.trimEnd()
        ?: error("Missing src/main/resources/$path")
}
