package com.kbox.day10_coroutines

import kotlinx.coroutines.*

/**
 * Day 10 — Suspend Functions & Structured Concurrency
 *
 * Structured concurrency: coroutines live in a scope.
 * When the scope is cancelled, ALL child coroutines are cancelled.
 * This prevents coroutine leaks (equivalent to thread leaks in Java).
 *
 * CoroutineScope:
 *   runBlocking   — blocks current thread (main / tests)
 *   coroutineScope — suspends, doesn't block — use inside suspend fns
 *   supervisorScope — child failures don't cancel siblings
 */

// Suspend functions compose naturally — just call them like regular functions
suspend fun callExternalApi(endpoint: String): String {
    delay(50)
    if (endpoint.contains("error")) throw RuntimeException("API error for $endpoint")
    return "Response from $endpoint"
}

suspend fun aggregateData(): Map<String, String> = coroutineScope {
    // coroutineScope waits for ALL children before returning
    // If any child throws, the whole scope is cancelled
    val users  = async { callExternalApi("/users") }
    val orders = async { callExternalApi("/orders") }
    val items  = async { callExternalApi("/items") }

    mapOf(
        "users"  to users.await(),
        "orders" to orders.await(),
        "items"  to items.await()
    )
}

suspend fun processWithTimeout(): String? =
    withTimeout(200) {               // throws TimeoutCancellationException if exceeded
        delay(100)
        "Completed in time"
    }

fun suspendFunctionsDemo() = runBlocking {
    println("── aggregateData (concurrent) ──")
    val start = System.currentTimeMillis()
    val data = aggregateData()
    println("Fetched in ${System.currentTimeMillis() - start}ms: $data")

    println()
    println("── withTimeout ──")
    try {
        val result = processWithTimeout()
        println("timeout result: $result")
    } catch (e: TimeoutCancellationException) {
        println("Timed out!")
    }

    println()
    println("── supervisorScope — siblings survive one failure ──")
    supervisorScope {
        val good = async { callExternalApi("/ok") }
        val bad  = async { callExternalApi("/error") }

        try { println("bad: ${bad.await()}") }
        catch (e: Exception) { println("bad failed: ${e.message}") }

        println("good still works: ${good.await()}")
    }

    println()
    println("── Cancellation ──")
    val job = launch {
        repeat(10) { i ->
            println("  working $i...")
            delay(50)
        }
    }
    delay(130)
    job.cancel()
    println("Job cancelled after ~130ms")
    println("Cancelled: ${job.isCancelled}")
}

fun main() = suspendFunctionsDemo()
