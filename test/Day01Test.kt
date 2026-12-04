import kotlin.test.Test

class Day01Test {
    private val input by lazy { readSolutionLines("Day01") }

    @Test
    fun `part 1`() {
        solve("Day01 Part 1", expected = 39288496) { Day01.part1(input) }
    }

    @Test
    fun `part 2`() {
        solve("Day01 Part 2", expected = 102181716) { Day01.part2(input) }
    }
}
