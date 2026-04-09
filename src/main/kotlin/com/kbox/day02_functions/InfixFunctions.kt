package com.kbox.day02_functions

/**
 * Day 02 — Infix Functions
 *
 * infix functions allow calling without dot or parentheses:
 *   a.plus(b)  →  a plus b
 *
 * Rules:
 *   - Must be member function or extension function
 *   - Must have exactly one parameter
 *   - Parameter cannot have default value or be vararg
 *
 * You already know infix from: 1..10, key to value (Pair), x in list
 */

data class Money(val amount: Double, val currency: String) {
    infix fun plus(other: Money): Money {
        require(currency == other.currency) { "Currency mismatch" }
        return Money(amount + other.amount, currency)
    }

    infix fun isMoreThan(other: Money): Boolean {
        require(currency == other.currency) { "Currency mismatch" }
        return amount > other.amount
    }
}

// Standard library infix you already use:
// mapOf("key" to "value")  — 'to' is an infix extension on Any
// x in list                 — 'in' uses contains() under the hood

fun infixDemo() {
    val wallet = Money(100.0, "USD")
    val bonus  = Money(50.0, "USD")

    val total = wallet plus bonus          // infix call
    println("Total: $total")

    println("wallet isMoreThan bonus: ${wallet isMoreThan bonus}")

    // Standard library infix
    val pair: Pair<String, Int> = "kotlin" to 2024
    println("pair: $pair")

    val range = 1..10
    println("5 in range: ${5 in range}")
    println("15 in range: ${15 in range}")
}

fun main() = infixDemo()
