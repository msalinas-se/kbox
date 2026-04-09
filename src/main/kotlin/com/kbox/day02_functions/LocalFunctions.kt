package com.kbox.day02_functions

/**
 * Day 02 — Local Functions
 *
 * Functions can be declared inside other functions.
 * They have access to the outer function's variables (closure).
 *
 * Use case: break complex logic into readable chunks
 * without polluting the class namespace.
 *
 * Java equivalent: private helper methods — but those are
 * accessible from the entire class, not scoped to one method.
 */

fun processOrder(orderId: String, items: List<String>, discount: Double): String {
    // Local function — only visible inside processOrder
    fun validate() {
        require(orderId.isNotBlank()) { "orderId cannot be blank" }
        require(items.isNotEmpty()) { "Order must have at least one item" }
        require(discount in 0.0..1.0) { "Discount must be between 0 and 1" }
    }

    // Local function with access to outer parameters (closure)
    fun formatItem(item: String, index: Int) = "${index + 1}. $item"

    validate()  // call local function

    val formatted = items.mapIndexed { i, item -> formatItem(item, i) }
    val summary = formatted.joinToString("\n")
    val discountPct = (discount * 100).toInt()

    return """
        Order: $orderId
        $summary
        Discount: $discountPct%
    """.trimIndent()
}

fun main() {
    val result = processOrder(
        orderId = "ORD-001",
        items = listOf("Laptop", "Mouse", "Keyboard"),
        discount = 0.10
    )
    println(result)
}
