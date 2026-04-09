package com.kbox.day01_basics

/**
 * Day 01 — String Templates
 *
 * Java:   String.format("Hello %s, you are %d", name, age)
 * Kotlin: "Hello $name, you are $age"
 *
 * For expressions use ${}: "Result: ${a + b}"
 * Raw strings (no escaping needed): triple quotes """..."""
 */

fun stringTemplatesDemo(): String {
    val name = "Mario"
    val age = 30

    // Simple interpolation
    val greeting = "Hello $name, you are $age years old"

    // Expression inside ${}
    val next = "Next year you'll be ${age + 1}"

    // Multiline raw string — no \n, no escaping
    val json = """
        {
            "name": "$name",
            "age": $age
        }
    """.trimIndent()

    // String methods — same as Java but terser
    val upper = name.uppercase()
    val repeated = "ab".repeat(3)   // "ababab"
    val contains = "Kotlin".contains("ot")

    println(greeting)
    println(next)
    println(json)
    println("upper=$upper, repeated=$repeated, contains=$contains")

    return greeting
}

fun main() = println(stringTemplatesDemo())
