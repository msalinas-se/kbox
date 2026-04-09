package com.kbox.day07_lambdas

/**
 * Day 07 — Inline Functions
 *
 * Every lambda creates an object at runtime (Function1, Function2...).
 * 'inline' tells the compiler to copy the function body at each call site —
 * no object, no virtual dispatch, zero overhead.
 *
 * Also enables 'reified' type parameters (see Day 11).
 *
 * Use inline when:
 *   - HOF called frequently in a hot path
 *   - You need 'reified' generics
 *   - Lambda needs to 'return' from the enclosing function (non-local return)
 */

// Without inline: creates a lambda object each call
fun measureNormal(block: () -> Unit): Long {
    val start = System.nanoTime()
    block()
    return System.nanoTime() - start
}

// With inline: compiler copies the body — no lambda object created
inline fun measure(block: () -> Unit): Long {
    val start = System.nanoTime()
    block()
    return System.nanoTime() - start
}

// crossinline — prevents non-local returns inside the lambda
inline fun runSafely(crossinline block: () -> Unit) {
    try {
        block()
    } catch (e: Exception) {
        println("Caught: ${e.message}")
    }
}

// noinline — opt specific lambda params out of inlining
inline fun parallel(
    noinline first: () -> Unit,   // stored as object (passed to Thread)
    second: () -> Unit            // inlined
) {
    val t = Thread(first)
    t.start()
    second()
    t.join()
}

fun inlineFunctionsDemo() {
    val elapsed = measure {
        var sum = 0L
        for (i in 1..1_000_000) sum += i
    }
    println("Elapsed: ${elapsed / 1_000_000}ms")

    runSafely {
        println("About to throw...")
        throw RuntimeException("oops")
        // println("this won't print")
    }
    println("Execution continues after runSafely")

    // Non-local return — 'return' exits the enclosing function, not just the lambda
    // This is only possible because measure is inline
    fun findFirst(list: List<Int>): Int {
        list.forEach { item ->
            if (item > 5) return item  // returns from findFirst, not just forEach
        }
        return -1
    }
    println("findFirst: ${findFirst(listOf(1, 3, 7, 2, 9))}")
}

fun main() = inlineFunctionsDemo()
