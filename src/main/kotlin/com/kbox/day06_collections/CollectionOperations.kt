package com.kbox.day06_collections

/**
 * Day 06 — Collection Operations
 *
 * Kotlin's collection API > Java Streams:
 *   - No .stream() call needed — operations directly on collections
 *   - More functions: groupBy, partition, windowed, chunked, associate, etc.
 *   - Eager by default (use Sequence for lazy evaluation)
 */

data class Order(
    val id: String,
    val customer: String,
    val amount: Double,
    val status: String,
    val items: List<String>
)

val sampleOrders = listOf(
    Order("O1", "Alice", 150.0, "PAID",    listOf("Laptop bag", "Mouse")),
    Order("O2", "Bob",   850.0, "PENDING", listOf("Monitor")),
    Order("O3", "Alice",  30.0, "PAID",    listOf("USB cable")),
    Order("O4", "Carol", 200.0, "PAID",    listOf("Keyboard", "Mouse pad")),
    Order("O5", "Bob",   120.0, "CANCELLED", listOf("Headphones")),
    Order("O6", "Carol", 500.0, "PENDING", listOf("Webcam", "Microphone"))
)

fun collectionOperationsDemo() {
    // filter — keep matching elements
    val paidOrders = sampleOrders.filter { it.status == "PAID" }
    println("Paid orders: ${paidOrders.size}")

    // map — transform each element
    val amounts = sampleOrders.map { it.amount }
    println("Amounts: $amounts")

    // reduce / sum / average
    val total = sampleOrders.sumOf { it.amount }
    val avg   = sampleOrders.map { it.amount }.average()
    println("Total: $total, Avg: $avg")

    // groupBy — Map<K, List<V>>
    // Java Streams: .collect(Collectors.groupingBy(...))
    val byStatus: Map<String, List<Order>> = sampleOrders.groupBy { it.status }
    byStatus.forEach { (status, orders) ->
        println("$status: ${orders.map { it.id }}")
    }

    // partition — splits into (matching, non-matching) Pair
    val (expensive, cheap) = sampleOrders.partition { it.amount >= 200 }
    println("Expensive: ${expensive.map { it.id }}")
    println("Cheap:     ${cheap.map { it.id }}")

    // associate — build a Map from a collection
    val orderById: Map<String, Order> = sampleOrders.associate { it.id to it }
    println("Order O3: ${orderById["O3"]?.customer}")

    // flatMap — flatten nested lists
    val allItems: List<String> = sampleOrders.flatMap { it.items }
    println("All items: $allItems")

    // distinct / distinctBy
    val customers = sampleOrders.map { it.customer }.distinct()
    println("Unique customers: $customers")

    // sortedByDescending
    val topOrders = sampleOrders.sortedByDescending { it.amount }.take(3)
    println("Top 3: ${topOrders.map { "${it.id}(${it.amount})" }}")

    // any / all / none
    println("any CANCELLED: ${sampleOrders.any { it.status == "CANCELLED" }}")
    println("all paid: ${sampleOrders.all { it.status == "PAID" }}")
    println("none REFUNDED: ${sampleOrders.none { it.status == "REFUNDED" }}")

    // count with predicate
    println("paid count: ${sampleOrders.count { it.status == "PAID" }}")
}

fun main() = collectionOperationsDemo()
