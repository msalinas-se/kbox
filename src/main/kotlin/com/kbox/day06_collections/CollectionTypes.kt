package com.kbox.day06_collections

/**
 * Day 06 — Collection Types
 *
 * Kotlin splits collections into read-only and mutable.
 * This is the most important design decision in Kotlin's stdlib.
 *
 *   listOf()        → read-only List<T>   (no add/remove)
 *   mutableListOf() → MutableList<T>      (full mutation)
 *
 * Same for Set and Map.
 * Note: "read-only" ≠ "immutable" — the underlying list can still be
 * mutated if you have a reference to it as MutableList.
 */

fun collectionTypesDemo() {
    // ── List ──────────────────────────────────────────────────────
    val readOnly: List<String> = listOf("Kotlin", "Java", "Scala")
    val mutable: MutableList<String> = mutableListOf("Kotlin", "Java")

    mutable.add("Scala")
    mutable.remove("Java")
    // readOnly.add("Go")  — compile error

    println("readOnly: $readOnly")
    println("mutable:  $mutable")

    // Common operations
    println("first: ${readOnly.first()}")
    println("last:  ${readOnly.last()}")
    println("size:  ${readOnly.size}")
    println("index: ${readOnly[1]}")
    println("contains: ${"Kotlin" in readOnly}")

    // ── Set ───────────────────────────────────────────────────────
    val set = setOf(1, 2, 3, 2, 1)   // duplicates removed
    val mutableSet = mutableSetOf(1, 2, 3)
    mutableSet.add(4)
    println("set: $set")             // [1, 2, 3]
    println("mutableSet: $mutableSet")

    // ── Map ───────────────────────────────────────────────────────
    val map: Map<String, Int> = mapOf(
        "one" to 1,
        "two" to 2,
        "three" to 3
    )
    val mutableMap = mutableMapOf("a" to 1)
    mutableMap["b"] = 2
    mutableMap.remove("a")

    println("map: $map")
    println("map[\"two\"]: ${map["two"]}")         // returns Int? (nullable)
    println("map[\"four\"]: ${map["four"]}")       // null — no exception
    println("getOrDefault: ${map.getOrDefault("four", 0)}")
    println("getOrElse: ${map.getOrElse("four") { 99 }}")
}

fun main() = collectionTypesDemo()
