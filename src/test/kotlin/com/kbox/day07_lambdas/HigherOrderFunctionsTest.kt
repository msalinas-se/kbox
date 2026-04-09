package com.kbox.day07_lambdas

import kotlin.test.*

class HigherOrderFunctionsTest {

    @Test fun `retry succeeds after failures`() {
        var attempts = 0
        val result = retry(3) {
            attempts++
            if (attempts < 2) throw RuntimeException("fail")
            "ok"
        }
        assertEquals("ok", result)
        assertEquals(2, attempts)
    }

    @Test fun `retry throws after all attempts`() {
        assertFailsWith<RuntimeException> {
            retry(3) { throw RuntimeException("always fail") }
        }
    }

    @Test fun `multiplier returns correct function`() {
        val triple = multiplier(3)
        assertEquals(9, triple(3))
        assertEquals(0, triple(0))
    }

    @Test fun `memoize caches results`() {
        var callCount = 0
        val fn = memoize<Int> { n -> callCount++; n * n }
        fn(5); fn(5); fn(5)
        assertEquals(1, callCount)  // computed only once
        fn(6)
        assertEquals(2, callCount)  // new value computed
    }
}
