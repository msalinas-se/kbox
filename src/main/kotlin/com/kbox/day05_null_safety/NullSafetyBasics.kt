package com.kbox.day05_null_safety

/**
 * Day 05 — Null Safety (the most important Kotlin feature)
 *
 * In Java, every reference can be null — NPE is a runtime surprise.
 * In Kotlin, nullability is part of the TYPE SYSTEM — checked at compile time.
 *
 *   String   = never null (guaranteed)
 *   String?  = can be null (must handle it explicitly)
 *
 * Operators:
 *   ?.   safe call — short-circuits to null if receiver is null
 *   ?:   Elvis operator — provide a default when null
 *   !!   not-null assertion — throws NPE if null (use sparingly)
 *   as?  safe cast — returns null instead of ClassCastException
 */

data class Address(val city: String, val zip: String?)
data class Customer(val name: String, val address: Address?)

fun nullSafetyDemo() {
    val customer1 = Customer("Mario", Address("Lima", "15001"))
    val customer2 = Customer("Ana", null)            // no address
    val customer3 = Customer("Bob", Address("NYC", null)) // no zip

    // Safe call (?.) — chain without NPE risk
    // Java equivalent: customer.getAddress() != null ? customer.getAddress().getCity() : null
    val city1: String? = customer1.address?.city   // "Lima"
    val city2: String? = customer2.address?.city   // null (no NPE)
    println("city1=$city1, city2=$city2")

    // Elvis (?:) — provide default when null
    // Java: city != null ? city : "Unknown"
    val city3 = customer2.address?.city ?: "Unknown"
    println("city3=$city3")

    // Chaining safe calls + Elvis
    val zip = customer3.address?.zip ?: "No ZIP"
    println("zip=$zip")

    // Safe cast (as?) — null instead of ClassCastException
    val any: Any = "Hello"
    val asString: String? = any as? String   // "Hello"
    val asInt: Int? = any as? Int            // null (no exception)
    println("asString=$asString, asInt=$asInt")

    // Non-null assertion (!!) — use only when you're certain
    // If null → throws KotlinNullPointerException
    val definitelyNotNull = customer1.address!!.city  // safe here, we know it's not null
    println("definitelyNotNull=$definitelyNotNull")

    // let — run a block only if not null
    // Java: if (address != null) { use(address) }
    customer1.address?.let { addr ->
        println("Customer lives in ${addr.city}")
    }

    customer2.address?.let {
        println("This won't print")
    } ?: println("customer2 has no address")
}

fun main() = nullSafetyDemo()
