package com.kbox.day10_coroutines

import kotlinx.coroutines.*

/**
 * Day 10 — Coroutine Basics
 *
 * Coroutines = lightweight concurrent code without threads.
 *
 * Key concepts:
 *   suspend fun   — can be paused and resumed (no thread blocked)
 *   launch        — fire and forget (returns Job)
 *   async/await   — returns a value (returns Deferred<T>)
 *   runBlocking   — bridges blocking code with coroutine world (use in main/tests)
 *   delay()       — non-blocking sleep (suspends, doesn't block the thread)
 *
 * Java equivalents:
 *   launch  ≈ CompletableFuture.runAsync()  or Thread.start()
 *   async   ≈ CompletableFuture.supplyAsync()
 *   await() ≈ .get() but non-blocking
 *   delay() ≈ Thread.sleep() but non-blocking
 */

// suspend function — can only be called from another suspend function or coroutine
suspend fun fetchUser(id: Int): String {
    delay(100)  // simulates network call — NON-BLOCKING
    return "User-$id"
}

suspend fun fetchOrders(userId: String): List<String> {
    delay(80)   // simulates DB query
    return listOf("Order-1", "Order-2", "Order-3")
}

fun coroutineBasicsDemo() = runBlocking {
    println("── Sequential ──")
    // Sequential execution — total time ≈ 100 + 80 = 180ms
    val start1 = System.currentTimeMillis()
    val user   = fetchUser(1)
    val orders = fetchOrders(user)
    println("$user → $orders  (${System.currentTimeMillis() - start1}ms)")

    println()
    println("── Concurrent with async/await ──")
    // Concurrent execution — total time ≈ max(100, 80) = 100ms
    val start2 = System.currentTimeMillis()
    val userDeferred   = async { fetchUser(2) }
    val extraDeferred  = async { fetchUser(3) }
    val user2 = userDeferred.await()
    val user3 = extraDeferred.await()
    println("Fetched: $user2 and $user3  (${System.currentTimeMillis() - start2}ms)")

    println()
    println("── launch (fire and forget) ──")
    val job = launch {
        delay(50)
        println("Background job done")
    }
    println("Job started, continuing...")
    job.join()   // wait for it to complete
    println("Job finished")

    println()
    println("── Multiple launches ──")
    val jobs = (1..5).map { i ->
        launch {
            delay((100 - i * 10).toLong())
            println("  Task $i completed")
        }
    }
    jobs.forEach { it.join() }
    println("All tasks done")
}

fun main() = coroutineBasicsDemo()
