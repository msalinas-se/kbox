package com.kbox.day03_oop

/**
 * Day 03 — The 'object' keyword (3 uses)
 *
 * 1. object declaration  → Singleton (thread-safe, lazy by JVM)
 * 2. companion object    → replaces Java's static members
 * 3. object expression   → anonymous class (replaces Java's new Interface() { ... })
 */

// ── 1. Singleton ──────────────────────────────────────────────────────────────
// Java: enum singleton or double-checked locking
// Kotlin: just 'object' — JVM guarantees one instance
object AppConfig {
    val appName = "kbox"
    var debugMode = false

    fun info() = "[$appName] debug=$debugMode"
}

// ── 2. Companion object ───────────────────────────────────────────────────────
// Java: public static Factory create() { ... }
// Kotlin: companion object holds static-like members
class Transaction private constructor(
    val id: String,
    val amount: Double,
    val type: String
) {
    companion object {
        private var counter = 0

        // Factory method — equivalent to Java static factory
        fun credit(amount: Double): Transaction {
            counter++
            return Transaction("TXN-$counter", amount, "CREDIT")
        }

        fun debit(amount: Double): Transaction {
            counter++
            return Transaction("TXN-$counter", amount, "DEBIT")
        }

        fun resetCounter() { counter = 0 }
    }

    override fun toString() = "Transaction($id, $type, $$amount)"
}

// ── 3. Object expression (anonymous class) ────────────────────────────────────
interface EventListener {
    fun onEvent(name: String)
    fun onError(message: String) = println("ERROR: $message")  // default impl
}

fun subscribe(listener: EventListener) {
    listener.onEvent("UserCreated")
    listener.onError("SomethingWentWrong")
}

fun main() {
    // Singleton — no 'new', no getInstance()
    println(AppConfig.info())
    AppConfig.debugMode = true
    println(AppConfig.info())

    // Companion object factory
    val t1 = Transaction.credit(100.0)
    val t2 = Transaction.debit(50.0)
    println(t1)
    println(t2)

    // Object expression — anonymous implementation inline
    subscribe(object : EventListener {
        override fun onEvent(name: String) = println("EVENT: $name")
        // onError has default impl — no need to override
    })
}
