private fun normalizeResourceName(name: String): String =
    if (name.endsWith(".txt")) name else "$name.txt"

private fun resourceClassLoader(): ClassLoader =
    Thread.currentThread().contextClassLoader ?: ClassLoader.getSystemClassLoader()

/**
 * Returns true if the given txt resource exists on the classpath.
 */
fun resourceExists(name: String): Boolean =
    resourceClassLoader().getResource(normalizeResourceName(name)) != null

/**
 * Reads trimmed text from the given input txt resource.
 */
fun readInput(name: String): String {
    val fileName = normalizeResourceName(name)
    val stream = resourceClassLoader().getResourceAsStream(fileName)
        ?: throw IllegalArgumentException(
            "Resource '$fileName' not found on classpath (expected in resources/$fileName or testResources/$fileName)"
        )
    return stream.bufferedReader().use { it.readText() }.replace("\r\n", "\n").trim()
}

/**
 * Reads lines from the given input txt resource.
 */
fun readInputAsLines(name: String): List<String> = readInput(name).lines()
