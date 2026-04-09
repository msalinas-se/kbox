package com.kbox.day02_functions

/**
 * Day 02 — Function Basics
 *
 * Kotlin functions are dramatically more expressive than Java methods:
 *   - Default parameter values (replaces method overloading chains)
 *   - Named arguments (replaces builder pattern for simple cases)
 *   - Single-expression functions (no braces, no return)
 *   - Top-level functions (no class container needed)
 */

// Default parameters — replaces 3 Java overloads in one declaration
// Java would need: greet(), greet(name), greet(name, greeting)
fun greet(name: String, greeting: String = "Hello", excited: Boolean = false): String {
    val suffix = if (excited) "!" else "."
    return "$greeting, $name$suffix"
}

// Single-expression function — no braces, no explicit return type
fun square(n: Int) = n * n

fun cube(n: Int) = n * n * n

// Named arguments — call arguments by name in any order
// Equivalent to a Builder pattern but without boilerplate
fun createUser(
    username: String,
    email: String,
    role: String = "USER",
    active: Boolean = true
): String = "[$role] $username <$email> active=$active"

// vararg — same concept as Java's varargs
fun sum(vararg numbers: Int): Int = numbers.sum()

// Nothing type — function that never returns (always throws)
fun fail(message: String): Nothing = throw IllegalStateException(message)

fun main() {
    println(greet("Mario"))                              // uses defaults
    println(greet("Mario", excited = true))              // named arg, skip greeting
    println(greet("Mario", greeting = "Hey", excited = true))

    println("square(5) = ${square(5)}")
    println("cube(3)   = ${cube(3)}")

    // Named arguments make call sites self-documenting
    val user = createUser(
        username = "msalinas",
        email = "mario@example.com",
        role = "ADMIN"
    )
    println(user)

    println("sum = ${sum(1, 2, 3, 4, 5)}")
}
