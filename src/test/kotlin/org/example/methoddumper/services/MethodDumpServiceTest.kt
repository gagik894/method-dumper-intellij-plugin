package org.example.methoddumper.services

import com.intellij.openapi.project.Project
import org.example.methoddumper.core.MethodExtractor
import org.example.methoddumper.io.JsonMethodWriter
import org.example.methoddumper.model.MethodData
import org.junit.jupiter.api.Test
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.kotlin.*
import java.io.File

class MethodDumpServiceTest {

    @Mock
    private lateinit var extractor: MethodExtractor

    @Mock
    private lateinit var writer: JsonMethodWriter

    @Mock
    private lateinit var project: Project

    @InjectMocks
    private lateinit var service: MethodDumpService

    @Test
    fun `dumpMethodsToDefaultLocation should not call writer if no methods are extracted`() {
        // Arrange
        whenever(extractor.extractFrom(project)).thenReturn(emptyList())

        // Act
        service.dumpMethodsToDefaultLocation(project)

        // Assert
        // Verify that the writer's write method was NEVER called.
        verify(writer, never()).write(any(), any())
    }


    @Test
    fun `dumpMethodsToCustomLocation should call writer with user-provided file`() {
        // Arrange
        val methods = listOf(MethodData("testMethod", "body"))
        val customFile = File("/custom/path/methods.json")
        whenever(extractor.extractFrom(project)).thenReturn(methods)

        // Act
        service.dumpMethodsToCustomLocation(project, customFile)

        // Assert
        // Verify the writer was called exactly once with the correct arguments.
        verify(writer).write(eq(customFile), eq(methods))
    }
}