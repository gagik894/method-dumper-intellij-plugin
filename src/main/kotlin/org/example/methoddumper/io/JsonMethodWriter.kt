package org.example.methoddumper.io

import com.google.gson.GsonBuilder
import org.example.methoddumper.model.MethodData
import java.io.File
import java.io.IOException

/**
 * Handles the serialization of method data to JSON and writing it to a file.
 *
 * This class is a pure I/O component and has no knowledge of the IntelliJ Platform
 * or the project structure. Its single responsibility is to write a given list of
 * [MethodData] to a specified [File].
 */
class JsonMethodWriter {

    /**
     * Serializes a list of methods to a pretty-printed JSON file at the specified location.
     *
     * @param outputFile The exact file to write the JSON content to.
     * @param methods The list of [MethodData] to write.
     */
    fun write(outputFile: File, methods: List<MethodData>) {
        val gson = GsonBuilder().setPrettyPrinting().create()
        val jsonOutput = gson.toJson(methods)

        try {
            outputFile.parentFile?.mkdirs()
            outputFile.writeText(jsonOutput)
            println("MethodDumper: Successfully dumped ${methods.size} methods to ${outputFile.absolutePath}")
        } catch (e: IOException) {
            println("MethodDumper Error: Failed to write to ${outputFile.absolutePath}. Reason: ${e.message}")
        }
    }
}