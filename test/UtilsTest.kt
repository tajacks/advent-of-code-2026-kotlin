import java.io.ByteArrayOutputStream
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class UtilsTest {
    @Test
    fun `resource helpers check existence and read text or lines`() {
        assertTrue(resourceExists("SampleFixture"))
        assertTrue(resourceExists("SampleFixture.txt"))
        assertFalse(resourceExists("DoesNotExist"))

        assertEquals("alpha\nbeta", readInput("SampleFixture"))
        assertEquals(listOf("alpha", "beta"), readInputAsLines("SampleFixture"))
    }

    @Test
    fun `missing resource throws clear error`() {
        val error = assertFailsWith<IllegalArgumentException> {
            readInput("MissingPuzzleInput")
        }
        assertEquals(
            "Resource 'MissingPuzzleInput.txt' not found on classpath (expected in resources/MissingPuzzleInput.txt or testResources/MissingPuzzleInput.txt)",
            error.message,
        )
    }

    @Test
    fun `solve prints timing and validates expected value when provided`() {
        val out = captureStdout {
            val unchecked = solve("Sample") { 42 }
            assertEquals(42, unchecked)
            val checked = solve("Sample", expected = 42) { 42 }
            assertEquals(42, checked)
        }
        assertTrue(out.contains("[Sample] 42 ("))

        assertFailsWith<AssertionError> {
            captureStdout { solve("Sample", expected = 99) { 42 } }
        }
    }

    private fun captureStdout(block: () -> Unit): String {
        val previous = System.out
        val buffer = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(buffer))
            block()
        } finally {
            System.setOut(previous)
        }
        return buffer.toString()
    }
}
