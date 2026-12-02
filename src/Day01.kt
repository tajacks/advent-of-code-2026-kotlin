fun main() {

    fun part1(input: List<String>): Int {
        return input.map { it.toInt() }
            .groupBy { it } // 42 to [42, 42, 42]
            .mapValues { it.value.size }
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .reduce { acc, i -> acc * i }
    }

    fun part2(input: List<String>): Int {
        return input.map { it.toInt() }
            .groupBy { it } // 42 to [42, 42, 42]
            .mapValues { it.value.size }
            .entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce { acc, i -> acc * i }
    }

    val input = readInput("Day01")

    part1(input).println()
    part2(input).println()
}
