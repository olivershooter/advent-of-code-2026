package aoc

fun main(args: Array<String>) {
    // Each day is a Kotlin `object` named aoc.dayNN.DayNN, so no registry to keep in sync.
    fun dayClass(day: Int) = runCatching { Class.forName("aoc.day%02d.Day%02d".format(day, day)) }.getOrNull()

    // No args: run the newest day that exists.
    val day = args.getOrNull(0)?.toInt() ?: (25 downTo 1).first { dayClass(it) != null }
    val part = args.getOrNull(1)?.toInt() ?: 1
    val solver = (dayClass(day) ?: error("No solution for day $day")).getField("INSTANCE").get(null) as Day
    val input = inputForDay(day)
    println(
        when (part) {
            1 -> solver.part1(input)
            2 -> solver.part2(input)
            else -> error("Part must be 1 or 2")
        }
    )
}
