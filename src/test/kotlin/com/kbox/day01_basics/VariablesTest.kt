package com.kbox.day01_basics

import kotlin.test.*

class VariablesTest {

    @Test fun `MAX_RETRIES is 3`() = assertEquals(3, MAX_RETRIES)

    @Test fun `APP_NAME is kbox`() = assertEquals("kbox", APP_NAME)

    @Test fun `int range contains 5`() = assertTrue(5 in 1..10)

    @Test fun `int range does not contain 11`() = assertFalse(11 in 1..10)

    @Test fun `until range excludes end`() {
        val r = 1 until 10
        assertFalse(10 in r)
        assertTrue(9 in r)
    }

    @Test fun `downTo step produces correct values`() {
        val list = (10 downTo 1 step 2).toList()
        assertEquals(listOf(10, 8, 6, 4, 2), list)
    }
}
