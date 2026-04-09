package com.kbox.day01_basics

import kotlin.test.*

class StringTemplatesTest {

    @Test fun `string template produces greeting`() {
        val result = stringTemplatesDemo()
        assertEquals("Hello Mario, you are 30 years old", result)
    }

    @Test fun `string repeat`() = assertEquals("ababab", "ab".repeat(3))

    @Test fun `trimIndent removes leading spaces`() {
        val raw = """
            hello
        """.trimIndent()
        assertEquals("hello", raw)
    }

    @Test fun `uppercase`() = assertEquals("KOTLIN", "kotlin".uppercase())

    @Test fun `contains`() {
        assertTrue("Kotlin".contains("ot"))
        assertFalse("Kotlin".contains("java"))
    }
}
