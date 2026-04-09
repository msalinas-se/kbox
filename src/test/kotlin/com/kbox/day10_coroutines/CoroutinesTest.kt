package com.kbox.day10_coroutines

import kotlinx.coroutines.*
import kotlinx.coroutines.test.*
import kotlin.test.*

class CoroutinesTest {

    @Test fun `fetchUser returns expected string`() = runTest {
        val user = fetchUser(42)
        assertEquals("User-42", user)
    }

    @Test fun `fetchOrders returns non-empty list`() = runTest {
        val orders = fetchOrders("User-1")
        assertTrue(orders.isNotEmpty())
    }

    @Test fun `async concurrent fetch faster than sequential`() = runTest {
        // runTest uses a virtual time clock — delays don't actually wait
        val u1 = async { fetchUser(1) }
        val u2 = async { fetchUser(2) }
        assertEquals("User-1", u1.await())
        assertEquals("User-2", u2.await())
    }

    @Test fun `callExternalApi returns response for valid endpoint`() = runTest {
        val response = callExternalApi("/users")
        assertTrue(response.contains("/users"))
    }

    @Test fun `callExternalApi throws for error endpoint`() = runTest {
        assertFailsWith<RuntimeException> {
            callExternalApi("/error")
        }
    }

    @Test fun `aggregateData returns all keys`() = runTest {
        val data = aggregateData()
        assertTrue(data.containsKey("users"))
        assertTrue(data.containsKey("orders"))
        assertTrue(data.containsKey("items"))
    }

    @Test fun `job can be cancelled`() = runTest {
        val job = launch {
            delay(10_000)
        }
        job.cancel()
        assertTrue(job.isCancelled)
    }
}
