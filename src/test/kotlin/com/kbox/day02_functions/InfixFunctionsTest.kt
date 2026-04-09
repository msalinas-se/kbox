package com.kbox.day02_functions

import kotlin.test.*

class InfixFunctionsTest {

    @Test fun `Money plus adds amounts`() {
        val a = Money(100.0, "USD")
        val b = Money(50.0, "USD")
        assertEquals(Money(150.0, "USD"), a plus b)
    }

    @Test fun `Money plus different currencies throws`() {
        val a = Money(100.0, "USD")
        val b = Money(50.0, "EUR")
        assertFailsWith<IllegalArgumentException> { a plus b }
    }

    @Test fun `Money isMoreThan compares amounts`() {
        val a = Money(100.0, "USD")
        val b = Money(50.0, "USD")
        assertTrue(a isMoreThan b)
        assertFalse(b isMoreThan a)
    }

    @Test fun `to creates Pair`() {
        val pair = "kotlin" to 2024
        assertEquals("kotlin", pair.first)
        assertEquals(2024, pair.second)
    }

    @Test fun `in operator checks range membership`() {
        assertTrue(5 in 1..10)
        assertFalse(15 in 1..10)
    }
}
