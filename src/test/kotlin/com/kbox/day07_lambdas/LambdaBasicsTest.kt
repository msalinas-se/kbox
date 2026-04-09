package com.kbox.day07_lambdas

import kotlin.test.*

class LambdaBasicsTest {

    @Test fun `lambda filters even numbers`() {
        val evens = listOf(1,2,3,4,5,6).filter { it % 2 == 0 }
        assertEquals(listOf(2,4,6), evens)
    }

    @Test fun `lambda maps values`() {
        val doubled = listOf(1,2,3).map { it * 2 }
        assertEquals(listOf(2,4,6), doubled)
    }

    @Test fun `lambda with two params`() {
        val indexed = listOf("a","b","c").mapIndexed { i, v -> "$i:$v" }
        assertEquals(listOf("0:a","1:b","2:c"), indexed)
    }

    @Test fun `lambda stored in variable`() {
        val isEven: (Int) -> Boolean = { it % 2 == 0 }
        assertTrue(isEven(4))
        assertFalse(isEven(3))
    }

    @Test fun `last expression is return value`() {
        val result = listOf(1,2,3).map {
            val x = it * 10
            x + 1   // implicit return
        }
        assertEquals(listOf(11,21,31), result)
    }
}
