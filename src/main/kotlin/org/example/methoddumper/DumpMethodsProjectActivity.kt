package org.example.methoddumper

import com.intellij.openapi.project.Project
import com.intellij.openapi.project.waitForSmartMode
import com.intellij.openapi.startup.ProjectActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.launch
import org.example.methoddumper.services.MethodDumpService

/**
 * A project activity that runs automatically when a project is opened.
 *
 * This activity triggers the method dumping process in the background,
 * utilizing the [MethodDumpService] to handle the core logic.
 *
 * By running this as a [ProjectActivity], we ensure that the operation
 * starts as soon as the project is ready, without requiring any user action.
 */
class MethodCollectorActivity : ProjectActivity {
    private val dumpService = MethodDumpService()

    override suspend fun execute(project: Project) {
        project.waitForSmartMode()
        CoroutineScope(currentCoroutineContext()).launch(Dispatchers.IO) {
            println("MethodDumper: Starting background scan on project open...")
            dumpService.dumpMethodsToDefaultLocation(project)
        }
    }
}