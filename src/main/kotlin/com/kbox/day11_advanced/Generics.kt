package com.kbox.day11_advanced

/**
 * Day 11 — Generics: reified, in/out variance
 *
 * Java generics suffer from TYPE ERASURE — at runtime, List<String> is just List.
 * Kotlin's 'reified' (with inline) gives you the actual type at runtime.
 *
 * Variance:
 *   out T (covariant)     = Java's <? extends T>  — producer
 *   in  T (contravariant) = Java's <? super T>    — consumer
 */

// ── reified — access generic type at runtime ──────────────────────────────────
// Java: you'd need to pass Class<T> as a parameter
// Kotlin: just add 'reified' and 'inline'
inline fun <reified T> List<*>.filterIsType(): List<T> =
    filterIsInstance<T>()

inline fun <reified T> parseJson(json: String): T {
    // In real code: use kotlinx.serialization or Gson
    println("  Parsing as ${T::class.simpleName}: $json")
    @Suppress("UNCHECKED_CAST")
    return json as T
}

inline fun <reified T : Any> safeCast(value: Any): T? =
    value as? T

// ── Variance ──────────────────────────────────────────────────────────────────

// out T (covariant) — can only PRODUCE T, not consume it
// "I give you T values" — safe to read, not to write
interface Producer<out T> {
    fun produce(): T
}

// in T (contravariant) — can only CONSUME T, not produce it
// "I accept T values" — safe to write, not to read
interface Consumer<in T> {
    fun consume(item: T)
}

// Concrete implementations
class NumberProducer : Producer<Number> {
    override fun produce(): Number = 42
}

class AnyConsumer : Consumer<Any> {
    override fun consume(item: Any) = println("  Consuming: $item")
}

fun genericsDemo() {
    println("── reified filterIsType ──")
    val mixed: List<Any> = listOf(1, "hello", 2.5, "world", true, 42)
    val strings: List<String> = mixed.filterIsType<String>()
    val ints: List<Int> = mixed.filterIsType<Int>()
    println("strings: $strings")
    println("ints:    $ints")

    println()
    println("── reified safeCast ──")
    val value: Any = "Kotlin"
    val asString = safeCast<String>(value)
    val asInt = safeCast<Int>(value)
    println("asString=$asString, asInt=$asInt")

    println()
    println("── variance ──")
    // out: NumberProducer can be used as Producer<Number> or Producer<Any>
    val producer: Producer<Any> = NumberProducer()  // covariant — widening is safe
    println("produced: ${producer.produce()}")

    // in: AnyConsumer can be used as Consumer<Any> or Consumer<String>
    val consumer: Consumer<String> = AnyConsumer()  // contravariant — narrowing is safe
    consumer.consume("hello from string consumer")
}

fun main() = genericsDemo()
