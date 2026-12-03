import java.time.Instant
import kotlin.io.println


fun main() {
    // For each row, compute the distance from the # you're on to the next right most #. If there is one, check DOWN
    // that many from the # you found and finally down that many from the first # you were on. If match, you found a
    // square. Increment. Repeat for each row.
    fun part1(input: List<String>): Int {
        val timeStart = Instant.now()
        var totalSquares = 0
        for (row in input.withIndex()) {
            for (character in row.value.withIndex()) {
                // The last character in a row can never start a square so we can safely skip it.
                // TODO: consider removing (over optimized?)
                if (character.index == row.value.length - 1) {
                    continue
                }

                // Found a hash. This is the outer loop. Kick off a check for rest of the row
                if (character.value == '#') {
                    val topLeftCornerIndex = character.index

                    var distanceTraveled = 0 // TODO Remove and replace with topRightCandidate?
                    // For the rest of the characters in the row
                    for (topRightCandidate in topLeftCornerIndex + 1..<row.value.length) {
                        distanceTraveled += 1
                        // Found a second # in the same row. Now we just need to check down twice, one for each corner
                        if (row.value[topRightCandidate] == '#') {
                            // Check and make sure we don't try and look PAST the end of the downward remaining rows
                            if (row.index + distanceTraveled >= input.size) {
                                break // We can break because no further entries will match this TODO: optimize that
                            // stop before we even get to a character check if we exceed limit of square sizes
                            }

                            val bottomRightCharacter = input[row.index + distanceTraveled][topRightCandidate]
                            val bottomLeftCharacter = input[row.index + distanceTraveled][topLeftCornerIndex]
                            if (bottomRightCharacter == '#' && bottomLeftCharacter == '#')  {
                                totalSquares += 1
                            }
                        }
                    }
                }
            }
        }
        val timeEnd = Instant.now()
        println(timeEnd.toEpochMilli() - timeStart.toEpochMilli())
        return totalSquares
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val input = readInputAsLines("Day03")

    part1(input).println()
    //part2(input).println()
}
