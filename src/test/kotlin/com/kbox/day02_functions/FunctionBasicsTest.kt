package com.kbox.day02_functions

import kotlin.test.*

class FunctionBasicsTest {

    @Test fun `greet uses defaults`() =
        assertEquals("Hello, Mario.", greet("Mario"))

    @Test fun `greet with custom greeting`() =
        assertEquals("Hey, Mario.", greet("Mario", "Hey"))

    @Test fun `greet excited adds exclamation`() =
        assertEquals("Hello, Mario!", greet("Mario", excited = true))

    @Test fun `greet all params`() =
        assertEquals("Hola, Mario!", greet("Mario", "Hola", excited = true))

    @Test fun `square returns correct value`() {
        assertEquals(25, square(5))
        assertEquals(0,  square(0))
        assertEquals(1,  square(-1))
    }

    @Test fun `cube returns correct value`() {
        assertEquals(27, cube(3))
        assertEquals(-8, cube(-2))
    }

    @Test fun `sum of vararg`() {
        assertEquals(15, sum(1, 2, 3, 4, 5))
        assertEquals(0,  sum())
    }

    @Test fun `fail throws IllegalStateException`() {
        assertFailsWith<IllegalStateException> { fail("test error") }
    }
}
