package com.kbox.day08_extensions

/**
 * Day 08 — Extension Functions & Properties
 *
 * Add methods to existing classes WITHOUT subclassing or modifying them.
 * Java equivalent: utility classes (StringUtils, CollectionUtils) — but ugly.
 *
 * Kotlin: "utils.capitalize(str)" becomes "str.capitalize()"
 *
 * Important: extensions are resolved STATICALLY at compile time.
 * They cannot override existing methods.
 */

// ── Extending standard library types ──────────────────────────────────────────

fun String.isPalindrome(): Boolean = this == this.reversed()

fun String.toSlug(): String = this
    .lowercase()
    .trim()
    .replace(Regex("[^a-z0-9\\s-]"), "")
    .replace(Regex("\\s+"), "-")

fun String.truncate(maxLength: Int, ellipsis: String = "..."): String =
    if (length <= maxLength) this
    else take(maxLength - ellipsis.length) + ellipsis

// Extension property — computed, no backing field
val String.wordCount: Int get() = if (isBlank()) 0 else trim().split(Regex("\\s+")).size

// Extending collections
fun <T> List<T>.secondOrNull(): T? = if (size >= 2) this[1] else null

fun <T> List<T>.rotateLeft(n: Int): List<T> {
    if (isEmpty()) return this
    val offset = n % size
    return drop(offset) + take(offset)
}

fun List<Int>.median(): Double {
    val sorted = sorted()
    val mid = sorted.size / 2
    return if (sorted.size % 2 == 0) (sorted[mid - 1] + sorted[mid]) / 2.0
    else sorted[mid].toDouble()
}

// ── Extending your own domain classes ─────────────────────────────────────────

data class Money(val amount: Double, val currency: String)

fun Money.format(): String = "$currency ${"%,.2f".format(amount)}"
fun Money.isZero(): Boolean = amount == 0.0
operator fun Money.plus(other: Money): Money {
    require(currency == other.currency)
    return copy(amount = amount + other.amount)
}

fun extensionFunctionsDemo() {
    println("── String extensions ──")
    println("racecar isPalindrome: ${"racecar".isPalindrome()}")
    println("hello isPalindrome: ${"hello".isPalindrome()}")
    println("slug: ${"Hello World! 2024".toSlug()}")
    println("truncate: ${"The quick brown fox jumps".truncate(15)}")
    println("wordCount: ${"hello world foo".wordCount}")

    println()
    println("── List extensions ──")
    val nums = listOf(1, 2, 3, 4, 5)
    println("secondOrNull: ${nums.secondOrNull()}")
    println("rotateLeft(2): ${nums.rotateLeft(2)}")
    println("median: ${listOf(1, 3, 5, 7, 9).median()}")

    println()
    println("── Domain extensions ──")
    val price = Money(1234.56, "USD")
    println("format: ${price.format()}")
    println("isZero: ${price.isZero()}")
    val tax = Money(123.46, "USD")
    println("total: ${(price + tax).format()}")
}

fun main() = extensionFunctionsDemo()
