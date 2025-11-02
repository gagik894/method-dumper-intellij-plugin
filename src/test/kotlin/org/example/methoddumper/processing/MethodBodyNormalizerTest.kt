package org.example.methoddumper.processing

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

/**
 * Unit tests for the [MethodBodyNormalizer] singleton object.
 *
 * These tests verify that the fixed normalization pipeline correctly cleans
 */
class MethodBodyNormalizerTest {

    @Test
    fun `normalize should preserve all comment types while applying all other formatting rules`() {
        // Arrange: A complex, messy method body with various comment types and formatting issues.
        val rawBodyWithComments = """
            {
                    // A single-line comment at the start.
                
                System.out.println("Hello");  // Trailing whitespace here ->   
                
                
                /*
                 * A multi-line comment with weird indentation.
                 */
                if (true) {
                    /** A Javadoc comment. */
                    System.out.println("World");
                }
                // A final comment.
            }
        """.trimIndent()

        // The expected output after all rules are applied.
        val expectedCleanedBody = """
            // A single-line comment at the start.

            System.out.println("Hello");

            /*
             * A multi-line comment with weird indentation.
             */
            if (true) {
                /** A Javadoc comment. */
                System.out.println("World");
            }
            // A final comment.
        """.trimIndent()

        // Act: Call the normalize function.
        val actualNormalizedBody = MethodBodyNormalizer.normalize(rawBodyWithComments)

        // Assert: The output should match the expected clean version exactly.
        assertThat(actualNormalizedBody).isEqualTo(expectedCleanedBody)
    }

    @Test
    fun `normalize should handle empty or malformed bodies gracefully`() {
        assertThat(MethodBodyNormalizer.normalize("{}")).isEmpty()
        assertThat(MethodBodyNormalizer.normalize("{\n    \n}")).isEmpty()
        assertThat(MethodBodyNormalizer.normalize("{")).isEmpty()
        assertThat(MethodBodyNormalizer.normalize("")).isEmpty()
        assertThat(MethodBodyNormalizer.normalize("no braces here")).isEqualTo("no braces here")
    }

    @Test
    fun `normalize should collapse multiple blank lines down to a single blank line`() {
        val rawBody = """
            {
                line1();
                
                
                
                line2();
            }
        """.trimIndent()

        val expected = """
            line1();
            
            line2();
        """.trimIndent()

        assertThat(MethodBodyNormalizer.normalize(rawBody)).isEqualTo(expected)
    }

    @Test
    fun `normalize should correctly handle comments that are the only content`() {
        val rawBody = """
            {
                // This is the only thing in the method.
            }
        """.trimIndent()

        val expected = "// This is the only thing in the method."

        assertThat(MethodBodyNormalizer.normalize(rawBody)).isEqualTo(expected)
    }
}