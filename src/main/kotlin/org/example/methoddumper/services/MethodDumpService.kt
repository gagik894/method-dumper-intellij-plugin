package org.example.methoddumper.services

import com.intellij.openapi.project.Project
import org.example.methoddumper.core.MethodExtractor
import org.example.methoddumper.io.JsonMethodWriter
import org.example.methoddumper.utils.ProjectFileUtils
import java.io.File

/**
 * A service responsible for extracting methods from a project and writing them to files.
 * It supports both default and user-specified output locations.
 */
class MethodDumpService {

    private val extractor = MethodExtractor()
    private val writer = JsonMethodWriter()

    /**
     * Extracts all methods from a project and writes them to the default output location.
     * This is intended for automated tasks, like the startup activity.
     *
     * @param project The project to process.
     */
    fun dumpMethodsToDefaultLocation(project: Project) {
        val methods = extractor.extractFrom(project)
        if (methods.isEmpty()) {
            println("MethodDumper: No Java methods found to dump.")
            return
        }

        val outputDir = ProjectFileUtils.getDefaultOutputDirectory(project)
        if (outputDir != null) {
            val outputFile = File(outputDir, ProjectFileUtils.DEFAULT_OUTPUT_FILENAME)
            writer.write(outputFile, methods)
        } else {
            println("MethodDumper Error: Could not determine default output directory.")
        }
    }

    /**
     * Extracts all methods from a project and writes them to a user-specified file.
     * This is intended for user-driven actions.
     *
     * @param project The project to process.
     * @param outputFile The exact destination file chosen by the user.
     */
    fun dumpMethodsToCustomLocation(project: Project, outputFile: File) {
        val methods = extractor.extractFrom(project)
        if (methods.isEmpty()) {
            println("MethodDumper: No Java methods found to dump.")
            return
        }
        writer.write(outputFile, methods)
    }
}