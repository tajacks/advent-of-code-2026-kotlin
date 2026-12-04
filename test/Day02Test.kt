import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {
    private val input by lazy { readSolutionInput("Day02") }

    @Test
    fun `part 1 sample from kdoc`() {
        assertEquals(7, Day02.part1("yro"))
    }

    @Test
    fun `part 1`() {
        solve("Day02 Part 1", expected = 3930) { Day02.part1(input) }
    }

    @Test
    fun `part 2`() {
        solve("Day02 Part 2", expected = 6433) { Day02.part2(input) }
    }
}
