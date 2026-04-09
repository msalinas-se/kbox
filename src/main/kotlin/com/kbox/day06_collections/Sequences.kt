package com.kbox.day06_collections

/**
 * Day 06 — Sequences (Lazy Evaluation)
 *
 * Collections: EAGER — each operation creates an intermediate list
 * Sequences:   LAZY  — operations are fused, no intermediate lists
 *
 * Equivalent to Java's Stream<T> — use for large datasets or infinite sequences.
 *
 * Rule of thumb:
 *   < 1000 elements  → use collections (simpler, fast enough)
 *   > 1000 elements  → consider sequences
 *   Infinite data    → must use sequences
 */

fun sequenceDemo() {
    // Eager (collections) — creates 3 intermediate lists
    val eagerResult = (1..10)
        .toList()
        .filter  { it % 2 == 0 }   // [2,4,6,8,10]
        .map     { it * it }        // [4,16,36,64,100]
        .take(3)                    // [4,16,36]
    println("Eager: $eagerResult")

    // Lazy (sequence) — processes element by element, stops at take(3)
    val lazyResult = (1..10)
        .asSequence()
        .filter  { it % 2 == 0 }
        .map     { it * it }
        .take(3)
        .toList()                   // terminal operation — triggers evaluation
    println("Lazy:  $lazyResult")

    // Infinite sequence — impossible with collections
    val infiniteInts = generateSequence(1) { it + 1 }   // 1, 2, 3, 4, ...
    val first10Even = infiniteInts
        .filter { it % 2 == 0 }
        .take(10)
        .toList()
    println("First 10 even: $first10Even")

    // Fibonacci via sequence
    val fibonacci = sequence {
        var a = 0L
        var b = 1L
        while (true) {
            yield(a)
            val next = a + b
            a = b
            b = next
        }
    }
    val first10Fib = fibonacci.take(10).toList()
    println("Fibonacci: $first10Fib")

    // Sequence from existing collection
    val data = (1..1_000_000)
    val sumOfSquaresOfFirstEvenDivisibleBy3 = data
        .asSequence()
        .filter { it % 2 == 0 }
        .filter { it % 3 == 0 }
        .map    { it.toLong() * it.toLong() }
        .take(5)
        .sum()
    println("Sum: $sumOfSquaresOfFirstEvenDivisibleBy3")
}

fun main() = sequenceDemo()
