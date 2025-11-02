package org.example.methoddumper.io

import org.assertj.core.api.Assertions.assertThat
import org.example.methoddumper.model.MethodData
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File

class JsonMethodWriterTest {

    @TempDir
    lateinit var tempDir: File

    private val writer = JsonMethodWriter()

    @Test
    fun `write should create a correctly formatted JSON file for multiple methods`() {
        // Arrange
        val methods = listOf(
            MethodData("sayHello", "System.out.println(\"Hello\");"),
            MethodData("sayGoodbye", "System.out.println(\"Goodbye\");")
        )
        val outputFile = File(tempDir, "methods.json")

        // Act
        writer.write(outputFile, methods)

        // Assert
        assertThat(outputFile).exists()
        val expectedJson = """
            [
              {
                "name": "sayHello",
                "body": "System.out.println(\"Hello\");"
              },
              {
                "name": "sayGoodbye",
                "body": "System.out.println(\"Goodbye\");"
              }
            ]
        """.trimIndent()
        assertThat(outputFile.readText()).isEqualToIgnoringWhitespace(expectedJson)
    }

    @Test
    fun `write should handle special characters in method bodies`() {
        // Arrange
        val methods = listOf(
            MethodData("withQuotes", "System.out.println(\"This is a \\\"quote\\\"\");")
        )
        val outputFile = File(tempDir, "special-chars.json")

        // Act
        writer.write(outputFile, methods)

        // Assert
        assertThat(outputFile).exists()
        // Gson should correctly escape the backslashes and quotes
        assertThat(outputFile.readText()).contains("\"System.out.println(\\\"This is a \\\\\\\"quote\\\\\\\"\");\"")
    }

    @Test
    fun `write should create an empty JSON array for an empty list`() {
        // Arrange
        val outputFile = File(tempDir, "empty.json")

        // Act
        writer.write(outputFile, emptyList())

        // Assert
        assertThat(outputFile).exists()
        assertThat(outputFile.readText()).isEqualTo("[]")
    }
}