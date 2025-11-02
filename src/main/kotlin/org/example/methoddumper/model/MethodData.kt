package org.example.methoddumper.model

/**
 * A DTO to hold the extracted information for a single Java method.
 *
 * @property name The name of the method.
 * @property body The complete text content of the method's body, including curly braces.
 */
data class MethodData(val name: String, val body: String)