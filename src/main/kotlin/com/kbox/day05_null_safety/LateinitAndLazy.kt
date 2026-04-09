package com.kbox.day05_null_safety

/**
 * Day 05 — lateinit and by lazy
 *
 * Problem: sometimes you can't initialize a property in the constructor
 * (e.g. DI frameworks, test setup, heavy resource loading).
 *
 * Solutions:
 *   lateinit var  → "I'll set this before first use, trust me" (DI pattern)
 *   by lazy       → "Initialize only on first access, cache the result"
 */

// ── lateinit ──────────────────────────────────────────────────────────────────
// - Only for var, non-null, non-primitive types
// - Throws UninitializedPropertyAccessException if accessed before init
// - Use case: Spring @Autowired fields, JUnit @BeforeEach setup
class UserService {
    // Simulating @Autowired — can't inject in constructor in some frameworks
    lateinit var repository: String  // in real code this would be a class

    fun isInitialized() = ::repository.isInitialized  // reflection check

    fun findUser(id: Long) = "$repository.findById($id)"
}

// ── by lazy ───────────────────────────────────────────────────────────────────
// - Only for val (immutable after initialization)
// - Thread-safe by default (LazyThreadSafetyMode.SYNCHRONIZED)
// - Initialized on first access, cached forever
// - Use case: expensive computations, DB connections, config parsing
class ReportGenerator(private val dataSource: String) {

    // This runs only once, on first access to 'header'
    val header: String by lazy {
        println("  [lazy] computing header...")
        "=== Report from $dataSource ==="
    }

    // Another lazy property dependent on the first
    val footer: String by lazy {
        println("  [lazy] computing footer...")
        "=== End of report ==="
    }

    fun generate(content: String): String {
        return "$header\n$content\n$footer"
    }
}

fun main() {
    // lateinit demo
    val service = UserService()
    println("initialized before: ${service.isInitialized()}")
    service.repository = "InMemoryRepo"
    println("initialized after: ${service.isInitialized()}")
    println(service.findUser(42))

    println()

    // lazy demo — notice header computes only on first access
    val generator = ReportGenerator("PostgreSQL")
    println("Generator created — lazy props NOT computed yet")
    println()

    val report = generator.generate("Sales Q1: $1M")
    println(report)

    println()
    println("Accessing header again — no recomputation:")
    println(generator.header)
}
