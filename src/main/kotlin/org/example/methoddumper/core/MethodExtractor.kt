package org.example.methoddumper.core

import ai.grazie.nlp.utils.normalization.Normalizer
import com.intellij.ide.highlighter.JavaFileType
import com.intellij.openapi.application.runReadAction
import com.intellij.openapi.project.Project
import org.example.methoddumper.model.MethodData
import com.intellij.psi.JavaRecursiveElementVisitor
import com.intellij.psi.PsiJavaFile
import com.intellij.psi.PsiManager
import com.intellij.psi.PsiMethod
import com.intellij.psi.search.FileTypeIndex
import com.intellij.psi.search.GlobalSearchScope
import org.example.methoddumper.processing.MethodBodyNormalizer


/**
 * Responsible for extracting method information from Java files within an IntelliJ project.
 *
 * This class interacts with the IntelliJ PSI (Program Structure Interface) to traverse
 * Java files and collect method data.
 */
class MethodExtractor{

    /**
     * Scans all Java files within the project's scope and extracts all non-empty methods.
     *
     * This operation is performed within a read action to ensure thread-safe access to the PSI.
     *
     * @param project The IntelliJ project to scan.
     * @return A list of [MethodData] objects representing the methods found.
     */
    fun extractFrom(project: Project): List<MethodData> {
        val methodsList = mutableListOf<MethodData>()

        runReadAction {
            val psiManager = PsiManager.getInstance(project)
            val projectScope = GlobalSearchScope.projectScope(project)

            val javaFiles = FileTypeIndex.getFiles(JavaFileType.INSTANCE, projectScope)

            for (virtualFile in javaFiles) {
                val psiFile = psiManager.findFile(virtualFile) as? PsiJavaFile ?: continue

                psiFile.accept(object : JavaRecursiveElementVisitor() {
                    override fun visitMethod(method: PsiMethod) {
                        super.visitMethod(method)


                        val methodName = method.name
                        val methodBody = method.body?.text

                        if (!methodBody.isNullOrEmpty()) {
                            val normalizedBody = MethodBodyNormalizer.normalize(methodBody)
                            methodsList.add(MethodData(methodName, normalizedBody))
                        }
                    }
                })
            }
        }
        return methodsList
    }
}