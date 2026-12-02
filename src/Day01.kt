fun main() {
    fun part1(input: List<String>): Int =
        idsByFrequency(input).takeLast(3).product()

    fun part2(input: List<String>): Int =
        idsByFrequency(input).take(3).product()

    val input = readInputAsLines("Day01")

    part1(input).println()
    part2(input).println()
}

// Sorted list of IDs, least to most frequent
private fun idsByFrequency(input: List<String>): List<Int> =
    input.groupingBy { it.toInt() }
        .eachCount()
        .entries
        .sortedBy { it.value }
        .map { it.key }

private fun List<Int>.product(): Int = reduce { acc, id -> acc * id }