package com.kbox.day11_advanced

import kotlin.test.*

class GenericsTest {

    @Test fun `filterIsType filters strings`() {
        val mixed: List<Any> = listOf(1, "hello", 2.5, "world", true)
        val strings = mixed.filterIsType<String>()
        assertEquals(listOf("hello", "world"), strings)
    }

    @Test fun `filterIsType filters ints`() {
        val mixed: List<Any> = listOf(1, "hello", 2, true, 3)
        val ints = mixed.filterIsType<Int>()
        assertEquals(listOf(1, 2, 3), ints)
    }

    @Test fun `safeCast returns value for correct type`() {
        val result = safeCast<String>("hello")
        assertEquals("hello", result)
    }

    @Test fun `safeCast returns null for wrong type`() {
        val result = safeCast<Int>("hello")
        assertNull(result)
    }

    @Test fun `Producer covariance`() {
        val producer: Producer<Any> = NumberProducer()
        assertNotNull(producer.produce())
    }

    @Test fun `Consumer contravariance`() {
        val consumer: Consumer<String> = AnyConsumer()
        // just verifying it compiles and runs without exception
        consumer.consume("test")
    }
}
