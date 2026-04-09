package com.kbox.day01_basics

/**
 * Day 01 — Basic Types & Type Conversions
 *
 * Java allows implicit widening: int → long is automatic.
 * Kotlin does NOT — you must call explicit conversion functions.
 * This catches bugs at compile time.
 */

fun typeConversionDemo() {
    val intVal: Int = 42

    // WRONG in Kotlin (compile error): val long: Long = intVal
    val long: Long = intVal.toLong()    // explicit conversion required
    val double: Double = intVal.toDouble()
    val str: String = intVal.toString()

    println("int=$intVal, long=$long, double=$double, str=$str")

    // Smart casts — compiler tracks type checks
    val any: Any = "Hello Kotlin"
    if (any is String) {
        // Inside this block, 'any' is automatically cast to String
        // No explicit (String) cast needed — unlike Java
        println("Length: ${any.length}")
    }

    // Ranges — very common in Kotlin, no Java equivalent
    val range = 1..10          // inclusive: 1, 2, ..., 10
    val exclusive = 1 until 10 // exclusive end: 1, 2, ..., 9
    val downward = 10 downTo 1 step 2  // 10, 8, 6, 4, 2

    println("5 in range: ${5 in range}")
    println("downward: ${downward.toList()}")
}

fun main() = typeConversionDemo()
