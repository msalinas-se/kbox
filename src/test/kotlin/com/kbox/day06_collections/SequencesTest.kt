package com.kbox.day06_collections

import kotlin.test.*

class SequencesTest {

    @Test fun `sequence filter and map lazy`() {
        val result = (1..100)
            .asSequence()
            .filter { it % 2 == 0 }
            .map { it * it }
            .take(3)
            .toList()
        assertEquals(listOf(4, 16, 36), result)
    }

    @Test fun `generateSequence produces infinite sequence`() {
        val evens = generateSequence(2) { it + 2 }
            .take(5)
            .toList()
        assertEquals(listOf(2, 4, 6, 8, 10), evens)
    }

    @Test fun `fibonacci sequence`() {
        val fib = sequence {
            var a = 0L; var b = 1L
            while (true) { yield(a); val n = a + b; a = b; b = n }
        }
        assertEquals(listOf(0L, 1L, 1L, 2L, 3L, 5L, 8L, 13L), fib.take(8).toList())
    }

    @Test fun `sequence and collection produce same result`() {
        val eager = (1..20).filter { it % 3 == 0 }.map { it * 2 }
        val lazy  = (1..20).asSequence().filter { it % 3 == 0 }.map { it * 2 }.toList()
        assertEquals(eager, lazy)
    }
}
