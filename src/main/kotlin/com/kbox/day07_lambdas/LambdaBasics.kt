package com.kbox.day07_lambdas

/**
 * Day 07 — Lambdas & Higher-Order Functions
 *
 * Lambda syntax:
 *   Java:   (x) -> x * 2
 *   Kotlin: { x -> x * 2 }
 *
 * Key Kotlin conventions:
 *   - 'it' — implicit single-parameter name
 *   - Trailing lambda — if last parameter is a function, move it outside ()
 *   - Function types: (Int, String) -> Boolean
 */

fun lambdaBasicsDemo() {
    // Lambda assigned to a variable
    // Type: (Int) -> Int
    val double: (Int) -> Int = { x -> x * 2 }
    val square: (Int) -> Int = { it * it }   // 'it' when single param

    println("double(5) = ${double(5)}")
    println("square(4) = ${square(4)}")

    // Passing lambdas to functions
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    // Full syntax
    val evens1 = numbers.filter({ n -> n % 2 == 0 })

    // Trailing lambda (last param outside parens)
    val evens2 = numbers.filter { n -> n % 2 == 0 }

    // With 'it' (single parameter)
    val evens3 = numbers.filter { it % 2 == 0 }

    println("evens: $evens3")

    // Multi-line lambda
    val processed = numbers.map {
        val doubled = it * 2
        val asString = "[$doubled]"
        asString  // last expression is the return value — no 'return' keyword
    }
    println("processed: $processed")

    // Lambda with multiple parameters
    val indexed = numbers.mapIndexed { index, value -> "$index:$value" }
    println("indexed: $indexed")

    // Storing lambda in a variable with explicit type
    val isEven: (Int) -> Boolean = { it % 2 == 0 }
    val isPositive: (Int) -> Boolean = { it > 0 }

    // Composing predicates
    val combined = numbers.filter { isEven(it) && isPositive(it) }
    println("combined: $combined")
}

fun main() = lambdaBasicsDemo()
