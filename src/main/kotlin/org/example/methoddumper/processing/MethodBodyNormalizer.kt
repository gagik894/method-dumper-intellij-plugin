package org.example.methoddumper.processing


/**
 * Utility object for normalizing method body strings.
 * This includes removing outer braces, excessive blank lines,
 * and trimming common indentation.
 */
object MethodBodyNormalizer {

    private val excessiveBlankLinesRegex = Regex("(\\r?\\n){3,}")
    private val trailingWhitespaceRegex = Regex("[ \\t]+$", RegexOption.MULTILINE)


    /**
     * Normalizes the given raw method body string.
     *
     * This function removes outer braces, excessive blank lines,
     * and trims common indentation from the method body.
     *
     * @param rawBody The raw method body string to normalize.
     * @return A normalized method body string.
     */
    fun normalize(rawBody: String): String {
        // Defensive check for invalid or empty input.
        if (rawBody.trim().length < 2) {
            return ""
        }

        val noBraces = removeBraces(rawBody)
        val noTrailingWhitespace = trailingWhitespaceRegex.replace(noBraces, "")
        val trimmedIndent = noTrailingWhitespace.trimIndent()

        return excessiveBlankLinesRegex.replace(trimmedIndent, "\n\n")
    }

    private fun removeBraces(body: String): String {
        val firstBrace = body.indexOf('{')
        val lastBrace = body.lastIndexOf('}')
        if (firstBrace != -1 && lastBrace != -1 && lastBrace > firstBrace) {
            return body.substring(firstBrace + 1, lastBrace)
        }
        return body.trim() // Fallback for unexpected format
    }
}