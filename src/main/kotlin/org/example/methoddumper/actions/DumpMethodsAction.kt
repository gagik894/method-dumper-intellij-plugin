package org.example.methoddumper.actions

import ai.grazie.utils.capitalize
import com.intellij.icons.AllIcons.FileTypes.Java
import com.intellij.ide.highlighter.JavaFileType
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.fileChooser.FileChooser
import com.intellij.openapi.fileChooser.FileChooserDescriptorFactory
import com.intellij.openapi.progress.ProgressIndicator
import com.intellij.openapi.progress.Task
import com.intellij.openapi.vfs.VfsUtil
import com.intellij.psi.search.FileTypeIndex
import com.intellij.psi.search.GlobalSearchScope
import org.example.methoddumper.services.MethodDumpService
import org.example.methoddumper.utils.ProjectFileUtils
import java.io.File

/**
 * An IntelliJ action that allows users to dump all Java methods from the current project
 * into a JSON file at a user-specified location.
 *
 * When triggered, it opens a directory chooser dialog for the user to select the destination folder.
 * It then performs the method extraction and writing process in a background task to keep the UI responsive.
 */
class DumpMethodsAction : AnAction() {
    private val dumpService = MethodDumpService()

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val descriptor = FileChooserDescriptorFactory.createSingleFolderDescriptor().apply {
            title = "Choose Destination Directory"
            description = "Select the folder where the '${ProjectFileUtils.DEFAULT_OUTPUT_FILENAME}' file will be saved."
        }

        FileChooser.chooseFile(descriptor, project, null) { selectedVirtualFile ->
            val selectedDir = VfsUtil.virtualToIoFile(selectedVirtualFile)
            val outputFile = File(selectedDir, ProjectFileUtils.DEFAULT_OUTPUT_FILENAME)

            object : Task.Backgroundable(project, "DUMPING_JAVA_METHODS", true) {
                override fun run(indicator: ProgressIndicator) {
                    indicator.text = "Dumping methods..."
                    dumpService.dumpMethodsToCustomLocation(project, outputFile)
                }
            }.queue()
        }
    }

    override fun getActionUpdateThread(): ActionUpdateThread {
        return ActionUpdateThread.BGT
    }

    override fun update(e: AnActionEvent) {
        // The action is only available if a project is open and it contains Java files
        e.presentation.isEnabled = e.project != null
        val hasJavaFiles = e.project?.let { FileTypeIndex.containsFileOfType(JavaFileType.INSTANCE, GlobalSearchScope.projectScope(it)) }
        e.presentation.isEnabled = hasJavaFiles == true
    }
}