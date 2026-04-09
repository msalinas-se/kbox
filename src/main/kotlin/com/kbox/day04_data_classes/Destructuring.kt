package com.kbox.day04_data_classes

/**
 * Day 04 — Destructuring Declarations
 *
 * Data classes auto-generate component1(), component2(), ... functions.
 * Kotlin uses these to unpack objects into individual variables.
 *
 * Java has no direct equivalent — closest is manual getters.
 */

data class Point(val x: Int, val y: Int)
data class HttpResponse(val status: Int, val body: String, val headers: Map<String, String>)

fun getMinMax(numbers: List<Int>): Pair<Int, Int> =
    numbers.min() to numbers.max()

fun destructuringDemo() {
    // Destructuring a data class
    val point = Point(10, 20)
    val (x, y) = point    // calls point.component1(), point.component2()
    println("x=$x, y=$y")

    // Skip components with underscore
    val response = HttpResponse(200, "OK", emptyMap())
    val (status, body, _) = response  // ignore headers
    println("status=$status, body=$body")

    // Destructuring in for loops — very common pattern
    val scores = listOf(
        "Alice" to 95,
        "Bob" to 87,
        "Carol" to 92
    )
    for ((name, score) in scores) {
        println("$name scored $score")
    }

    // Destructuring maps
    val config = mapOf("host" to "localhost", "port" to "8080")
    for ((key, value) in config) {
        println("  $key → $value")
    }

    // Destructuring function return values
    val numbers = listOf(3, 1, 4, 1, 5, 9, 2, 6)
    val (min, max) = getMinMax(numbers)
    println("min=$min, max=$max")

    // Lambda destructuring
    val pairs = listOf(1 to "one", 2 to "two", 3 to "three")
    pairs.forEach { (num, word) -> println("$num = $word") }
}

fun main() = destructuringDemo()
