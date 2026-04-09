package com.kbox.day09_sealed_when

/**
 * Day 09 — when Expressions
 *
 * 'when' is both a statement (like Java switch) and an EXPRESSION (returns a value).
 * No fallthrough by default (no 'break' needed).
 * Works with any type, not just Int/String/Enum.
 *
 * Java 14+ switch expression is the closest equivalent.
 */

enum class DayOfWeek { MON, TUE, WED, THU, FRI, SAT, SUN }

fun whenExpressionsDemo() {
    val day = DayOfWeek.WED

    // when as EXPRESSION — returns a value, must be exhaustive
    val type = when (day) {
        DayOfWeek.SAT, DayOfWeek.SUN -> "Weekend"
        DayOfWeek.MON, DayOfWeek.FRI -> "Edge weekday"
        else -> "Mid-week"
    }
    println("$day → $type")

    // when without argument — acts like if-else chain (but nicer)
    val score = 82
    val grade = when {
        score >= 90 -> "A"
        score >= 80 -> "B"
        score >= 70 -> "C"
        score >= 60 -> "D"
        else        -> "F"
    }
    println("score=$score → grade=$grade")

    // when with type checks (smart cast)
    fun describe(x: Any): String = when (x) {
        is Int    -> "Int: $x (doubled = ${x * 2})"   // x is smart-cast to Int here
        is String -> "String: '$x' (length=${x.length})"
        is List<*> -> "List with ${x.size} elements"
        is Boolean -> if (x) "TRUE" else "FALSE"
        else       -> "Unknown: $x"
    }
    println(describe(42))
    println(describe("kotlin"))
    println(describe(listOf(1, 2, 3)))
    println(describe(true))

    // when with ranges
    val age = 25
    val category = when (age) {
        in 0..12   -> "Child"
        in 13..17  -> "Teen"
        in 18..64  -> "Adult"
        in 65..Int.MAX_VALUE -> "Senior"
        else -> "Unknown"
    }
    println("age=$age → $category")

    // when captures returned value
    val httpStatus = 404
    val message = when (httpStatus) {
        200 -> "OK"
        201 -> "Created"
        400 -> "Bad Request"
        401 -> "Unauthorized"
        403 -> "Forbidden"
        404 -> "Not Found"
        500 -> "Internal Server Error"
        in 500..599 -> "Server Error"
        else -> "Unknown status"
    }
    println("HTTP $httpStatus: $message")
}

fun main() = whenExpressionsDemo()
