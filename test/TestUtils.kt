import org.junit.jupiter.api.Assumptions
import java.util.Locale
import kotlin.test.assertEquals
import kotlin.time.Duration
import kotlin.time.DurationUnit
import kotlin.time.measureTimedValue

/**
 * Times [block], prints `[label] <result> (<duration>)`, and checks [expected] if provided.
 */
fun <T> solve(label: String, expected: T? = null, block: () -> T): T {
    val (actual, duration) = measureTimedValue(block)
    println("[$label] $actual (${formatDuration(duration)})")
    if (expected != null) {
        assertEquals(expected, actual, "$label mismatch")
    }
    return actual
}

fun readSolutionInput(name: String): String {
    assumeInput(name)
    return readInput(name)
}

fun readSolutionLines(name: String): List<String> {
    assumeInput(name)
    return readInputAsLines(name)
}

private fun assumeInput(name: String) {
    Assumptions.assumeTrue(
        resourceExists(name),
        "Skipping: resources/$name.txt not found"
    )
}

private fun formatDuration(duration: Duration): String {
    val micros = duration.toDouble(DurationUnit.MICROSECONDS)
    if (micros < 1_000.0) {
        return String.format(Locale.US, "%.0f µs", micros)
    }
    val millis = duration.toDouble(DurationUnit.MILLISECONDS)
    if (millis < 1_000.0) {
        return String.format(Locale.US, "%.2f ms", millis)
    }
    val seconds = duration.toDouble(DurationUnit.SECONDS)
    return String.format(Locale.US, "%.2f s", seconds)
}
