package org.example.methoddumper.utils

import com.intellij.openapi.project.Project
import com.intellij.openapi.roots.CompilerProjectExtension
import com.intellij.openapi.vfs.VfsUtil
import java.io.File

/**
 * A utility object providing helper functions related to the project's file structure.
 * This includes methods to retrieve the default output directory for generated files.
 */
object ProjectFileUtils {

    const val DEFAULT_OUTPUT_FILENAME = "methods.json"

    /**
     * Retrieves the project's home directory.
     *
     * Primary source: `project.basePath`.
     * Fallback: parent of the compiler output directory if available.
     *
     * @param project The current project.
     * @return A [File] representing the project home directory, or null if not found.
     */
    fun getDefaultOutputDirectory(project: Project): File? {
        project.basePath?.let { return File(it) }

        CompilerProjectExtension.getInstance(project)?.compilerOutputUrl?.let {
            val outputFile = File(VfsUtil.urlToPath(it))
            return outputFile.parentFile ?: outputFile
        }

        return null
    }
}