package org.example

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class MainTest {

    private fun runMainAndCapture(): String {
        val originalOut = System.out
        val baos = ByteArrayOutputStream()
        val ps = PrintStream(baos)
        System.setOut(ps)
        try {
            main()
        } finally {
            System.out.flush()
            System.setOut(originalOut)
        }
        return baos.toString().trim()
    }

    @Test
    fun `prints greeting with Kotlin`() {
        val output = runMainAndCapture()
        assertTrue(
            output.lines().first().matches(Regex("Hello,\\s*Kotlin!")),
            "Expected first line to greet Kotlin, but was: ${'$'}{output.lines().firstOrNull()}"
        )
    }

    @Test
    fun `prints numbers from 1 to 5`() {
        val output = runMainAndCapture()
        val lines = output.lines()
        // Collect the lines that start with "i = "
        val iLines = lines.filter { it.startsWith("i = ") }
        val expected = listOf("i = 1", "i = 2", "i = 3", "i = 4", "i = 5")
        assertTrue(
            iLines == expected,
            "Expected loop output ${'$'}expected but got ${'$'}iLines\nFull output was:\n${'$'}output"
        )
    }
}
