package com.kbox.day05_null_safety

/**
 * Day 05 — Kotlin Nullable vs Java Optional
 *
 * Java Optional<T> was added to signal "this might not exist"
 * but it's a wrapper object — not enforced by the type system.
 * You can still return null from an Optional-returning method.
 *
 * Kotlin's nullable types ARE the type system — the compiler
 * forces you to handle null at every step.
 */

// Simulating a repository returning nullable results
data class Product(val id: Long, val name: String, val price: Double)

object ProductRepository {
    private val products = mapOf(
        1L to Product(1L, "Laptop", 999.99),
        2L to Product(2L, "Mouse", 29.99),
        3L to Product(3L, "Keyboard", 79.99)
    )

    // Kotlin: return type makes nullability explicit
    // Java Optional: Optional<Product> findById(Long id)
    fun findById(id: Long): Product? = products[id]

    // Returns empty list, never null — List<T> vs List<T>?
    fun findByMaxPrice(max: Double): List<Product> =
        products.values.filter { it.price <= max }
}

fun processProduct(id: Long) {
    // Must handle null explicitly — compiler enforces it
    val product: Product? = ProductRepository.findById(id)

    // Option 1: if check (smart cast inside block)
    if (product != null) {
        println("Found: ${product.name} at \$${product.price}")  // smart cast to Product
    }

    // Option 2: safe call + Elvis
    val name = product?.name ?: "NOT FOUND"
    println("Name: $name")

    // Option 3: let block
    product?.let {
        println("Processing ${it.name}...")
    } ?: println("Product $id not found, skipping")

    // Option 4: takeIf / takeUnless — filter with predicate
    val affordable = ProductRepository.findById(2L)?.takeIf { it.price < 50.0 }
    println("Affordable: $affordable")
}

fun main() {
    println("── Found ──")
    processProduct(1L)
    println()
    println("── Not found ──")
    processProduct(99L)
    println()

    // Comparison with Java-style Optional pattern (simulated)
    println("── Cheap products ──")
    ProductRepository.findByMaxPrice(100.0).forEach {
        println("  ${it.name}: \$${it.price}")
    }
}
