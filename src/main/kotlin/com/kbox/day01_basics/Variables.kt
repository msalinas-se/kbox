package com.kbox.day01_basics

/**
 * Day 01 — Variables & Types
 *
 * Java → Kotlin mapping:
 *   final int x = 5;    →  val x: Int = 5   (immutable)
 *   int y = 5;          →  var y: Int = 5   (mutable)
 *   static final PI=3.14 → const val PI = 3.14  (compile-time constant)
 *
 * Key insight: type inference means you rarely need to write the type explicitly.
 */

// Top-level constants — no class needed (unlike Java's public static final)
const val MAX_RETRIES = 3
const val APP_NAME = "kbox"

fun variablesDemo() {
    // val = final in Java — cannot be reassigned
    val name: String = "Mario"
    val age = 30           // type inferred as Int — no need to write Int explicitly

    // var = mutable variable
    var counter = 0
    counter++              // ok
    // name = "other"      // compile error — val is immutable

    println("name=$name, age=$age, counter=$counter")

    // Kotlin has no primitives — everything is an object
    // but the compiler optimises to JVM primitives where possible
    val big: Long = 1_000_000L       // underscores for readability (like Java)
    val pi: Double = 3.14159
    val flag: Boolean = true
    val letter: Char = 'K'

    println("big=$big, pi=$pi, flag=$flag, letter=$letter")
}

fun main() = variablesDemo()
