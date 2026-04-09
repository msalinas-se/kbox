package com.kbox.day07_lambdas

/**
 * Day 07 — Higher-Order Functions
 *
 * Functions that take other functions as parameters or return them.
 * Java equivalent: methods that accept Functional Interfaces (Predicate, Function, Consumer).
 *
 * Kotlin: no need for wrapper interfaces — use function types directly.
 *   Java:   Function<String, Integer>
 *   Kotlin: (String) -> Int
 */

// HOF: takes a function as parameter
fun <T> retry(times: Int, operation: () -> T): T {
    var lastException: Exception? = null
    repeat(times) { attempt ->
        try {
            return operation()
        } catch (e: Exception) {
            lastException = e
            println("  Attempt ${attempt + 1} failed: ${e.message}")
        }
    }
    throw lastException ?: IllegalStateException("All $times attempts failed")
}

// HOF: returns a function (function factory)
fun multiplier(factor: Int): (Int) -> Int = { it * factor }

// HOF: takes and returns a function (function transformer)
fun <T> memoize(fn: (T) -> Int): (T) -> Int {
    val cache = mutableMapOf<T, Int>()
    return { input ->
        cache.getOrPut(input) {
            println("  [cache miss] computing for $input")
            fn(input)
        }
    }
}

// HOF for pipeline/middleware pattern (common in Ktor, Spring WebFlux)
typealias Handler = (String) -> String

fun withLogging(handler: Handler): Handler = { request ->
    println("  → request: $request")
    val response = handler(request)
    println("  ← response: $response")
    response
}

fun withValidation(handler: Handler): Handler = { request ->
    require(request.isNotBlank()) { "Request cannot be blank" }
    handler(request)
}

fun higherOrderFunctionsDemo() {
    // Using retry HOF with trailing lambda
    var attempts = 0
    val result = retry(3) {
        attempts++
        if (attempts < 3) throw RuntimeException("Not ready yet")
        "Success after $attempts attempts"
    }
    println("result: $result")
    println()

    // Function factory — returns a configured function
    val triple = multiplier(3)
    val tenX   = multiplier(10)
    println("triple(4) = ${triple(4)}")
    println("tenX(5)   = ${tenX(5)}")
    println()

    // Memoization
    val expensiveCalc: (Int) -> Int = { n ->
        Thread.sleep(1)  // simulating expensive work
        n * n
    }
    val memoized = memoize(expensiveCalc)
    println("memoized(5) = ${memoized(5)}")  // cache miss
    println("memoized(5) = ${memoized(5)}")  // cache hit
    println("memoized(6) = ${memoized(6)}")  // cache miss
    println()

    // Middleware pipeline
    val handler: Handler = { req -> "RESPONSE for $req" }
    val pipeline = withLogging(withValidation(handler))
    pipeline("GET /users")
}

fun main() = higherOrderFunctionsDemo()
