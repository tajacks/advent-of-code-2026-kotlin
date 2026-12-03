private const val WAYPOINTS = "roygbv"

/**
 * Calculates the distance between two characters on the repeating 'roygbv' carousel
 * First, take where we're going and subtract where we're coming from. The value is either positive (forward),
 * negative (the value is "behind" us but we can only move forward...), or zero (the same character, one loop forward).
 * Going from o to v = 5 - 1 = 4
 * Going from r to r = 0 - 0 = 0
 * Going from y to r = 0 - 2 = -2
 * Going from b to g = 3 - 4 = -1
 *
 * The `mod` function performs flooring division and guarantees the result is either 0 or the same sign as the divisor
 * which in our case is positive (+) 6.
 * 4.mod(6) = 4
 * 0.mod(6) = 0
 * (-2).mod(6) = 4
 * (-1).mod(6) = 5
 *
 * The 4/0 cases make sense since 4 % 6 is just the leftover of 4, for example, since the entire input is remainder. But
 * what about the negative cases? This function effectively finds the nearest multiple of divisor (6) that is at or
 * below the dividend and then counts up to the dividend. Some examples:
 * 13.mod(6): Multiple of 6 at or below 13 is 12. Counting from 12 -> 13 gives 1 (one remainder)
 * 4.mod(6): Multiple of 6 at or below 4 is 0. Counting up from 0 -> 4 gives 4 (4 is remainder)
 * (-1).mod(6): The multiple at or below -1 is -6. It is NOT zero because 0 is above -1. Counting from -6 -> -1 = 5.
 * (-2).mod(6): The multiple at or below -2 is -6. It is NOT zero because 0 is above -2. Counting from -6 -> -2 = 4.
 */
private fun distance(from: Char, to: Char): Int {
    val stepsBetween = (WAYPOINTS.indexOf(to) - WAYPOINTS.indexOf(from)).mod(6)
    return if (stepsBetween == 0) 6 else stepsBetween
}

/**
 * "zipWithNext" was new to me. This version takes a transform function and applies it to pairs in the iterable.
 * Prefix it with 'r' since we always start on 'r'.
 * Example:
 * [y, r, o]
 * [r, y, r, o]
 * []
 * +distance(r, y) = [2] [y, r, o]
 * +distance(y, r) = [2, 4]
 * +distance(r, 0) = [2, 4, 1]
 * sum = 7
 */
private fun travel(program: Iterable<Char>): Int =
    (listOf('r') + program).zipWithNext(::distance).sum()

fun main() {

    fun part1(input: String): Int = travel(input.asIterable())

    fun part2(input: String) =
        travel(input.toList().sortedBy { (6 - WAYPOINTS.indexOf(it)) % 6 })

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

