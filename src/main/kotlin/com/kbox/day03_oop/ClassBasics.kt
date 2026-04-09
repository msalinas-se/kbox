package com.kbox.day03_oop

/**
 * Day 03 — Classes
 *
 * Key differences vs Java:
 *   - Classes are FINAL by default (must use 'open' to allow inheritance)
 *   - Primary constructor is in the class header
 *   - No 'new' keyword
 *   - Properties declared in constructor with val/var
 *   - init{} block replaces constructor body
 */

// Primary constructor with properties declared inline
// Java equivalent: class BankAccount { private final String id; private double balance; ... }
class BankAccount(
    val id: String,               // val = read-only property (getter only)
    val owner: String,
    private var balance: Double = 0.0  // var = mutable property
) {
    // init block runs after primary constructor
    // Equivalent to constructor body in Java
    init {
        require(id.isNotBlank()) { "Account id cannot be blank" }
        require(balance >= 0) { "Initial balance cannot be negative" }
        println("Account $id created for $owner")
    }

    // Secondary constructor — must delegate to primary with 'this(...)'
    constructor(id: String, owner: String) : this(id, owner, 0.0)

    fun deposit(amount: Double) {
        require(amount > 0) { "Deposit amount must be positive" }
        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount > 0) { "Withdrawal amount must be positive" }
        require(balance >= amount) { "Insufficient funds" }
        balance -= amount
    }

    fun getBalance(): Double = balance

    // Computed property — no field, just a getter
    val isVip: Boolean get() = balance > 10_000.0

    override fun toString() = "BankAccount(id=$id, owner=$owner, balance=$balance)"
}

fun main() {
    val acc = BankAccount("ACC-001", "Mario", 500.0)
    acc.deposit(200.0)
    acc.withdraw(100.0)
    println(acc)
    println("VIP: ${acc.isVip}")
    // acc.balance  — compile error, balance is private
}
