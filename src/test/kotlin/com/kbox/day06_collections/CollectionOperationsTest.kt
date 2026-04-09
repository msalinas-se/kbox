package com.kbox.day06_collections

import kotlin.test.*

class CollectionOperationsTest {

    @Test fun `filter keeps matching elements`() {
        val paid = sampleOrders.filter { it.status == "PAID" }
        assertTrue(paid.all { it.status == "PAID" })
        assertEquals(3, paid.size)
    }

    @Test fun `map transforms each element`() {
        val ids = sampleOrders.map { it.id }
        assertEquals(sampleOrders.size, ids.size)
        assertTrue(ids.contains("O1"))
    }

    @Test fun `sumOf accumulates correctly`() {
        val total = sampleOrders.sumOf { it.amount }
        assertEquals(1850.0, total, 0.001)
    }

    @Test fun `groupBy groups by key`() {
        val byStatus = sampleOrders.groupBy { it.status }
        assertTrue(byStatus.containsKey("PAID"))
        assertTrue(byStatus.containsKey("PENDING"))
        assertEquals(3, byStatus["PAID"]?.size)
    }

    @Test fun `partition splits correctly`() {
        val (expensive, cheap) = sampleOrders.partition { it.amount >= 200 }
        assertTrue(expensive.all { it.amount >= 200 })
        assertTrue(cheap.all { it.amount < 200 })
    }

    @Test fun `flatMap flattens nested lists`() {
        val allItems = sampleOrders.flatMap { it.items }
        assertTrue(allItems.isNotEmpty())
        assertTrue(allItems.contains("Laptop bag"))
    }

    @Test fun `distinct removes duplicates`() {
        val customers = sampleOrders.map { it.customer }.distinct()
        assertEquals(3, customers.size)
    }

    @Test fun `any returns true if any element matches`() {
        assertTrue(sampleOrders.any { it.status == "CANCELLED" })
        assertFalse(sampleOrders.any { it.status == "REFUNDED" })
    }

    @Test fun `none returns true if no element matches`() {
        assertTrue(sampleOrders.none { it.status == "REFUNDED" })
    }

    @Test fun `count with predicate`() {
        assertEquals(3, sampleOrders.count { it.status == "PAID" })
    }
}
