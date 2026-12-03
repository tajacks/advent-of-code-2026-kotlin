private const val WAYPOINTS = "roygbv"

fun distance(from: Char, to: Char): Int =
    (WAYPOINTS.indexOf(to) - WAYPOINTS.indexOf(from) - 1).mod(6) + 1

fun travel(program: Iterable<Char>): Int =
    (listOf('r') + program).zipWithNext(::distance).sum()

fun main() {

    fun part1(input: String): Int = travel(input.asIterable())

    fun part2(input: String) =
        travel(input.toList().sortedBy { (6 - WAYPOINTS.indexOf(it)) % 6 })

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

