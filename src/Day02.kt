fun main() {
    
    val waypoints: Map<Char, Int> = mapOf(
        'r' to 1,
        'o' to 2,
        'y' to 3,
        'g' to 4,
        'b' to 5,
        'v' to 6,
    )

    fun Char.distanceTo(target: Char): Int  =
        when {
            this == target -> 6
            waypoints.getValue(target) > waypoints.getValue(this) -> waypoints.getValue(target) - waypoints.getValue(this)
            else -> (6 - waypoints.getValue(this)) + waypoints.getValue(target)
        }

    fun part1(input: String): Int {
        val instructions = input.toCharArray()

        return instructions.fold('r' to 0) { acc, target ->
            target to acc.second + acc.first.distanceTo(target)
        }.second
    }

    fun part2(input: String): Int {
        val totalInstructions = input.toCharArray().groupBy { it }

        val newInstructions = buildList {
            totalInstructions['r']?.let(::addAll)
            totalInstructions['v']?.let(::addAll)
            totalInstructions['b']?.let(::addAll)
            totalInstructions['g']?.let(::addAll)
            totalInstructions['y']?.let(::addAll)
            totalInstructions['o']?.let(::addAll)
        }

        return newInstructions.fold('r' to 0) { acc, target ->
            target to acc.second + acc.first.distanceTo(target)
        }.second
    }

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

