package com.kbox.day04_data_classes

/**
 * Day 04 — Data Classes
 *
 * 'data class' auto-generates:
 *   - equals() and hashCode() — structural, not referential
 *   - toString()
 *   - copy() — immutable update pattern
 *   - componentN() — for destructuring
 *
 * Java equivalent: Lombok @Data or Java 21 Records
 * Key difference from Records: data classes can be mutable (var) and can extend classes
 */

data class User(
    val id: Long,
    val username: String,
    val email: String,
    val role: String = "USER",
    val active: Boolean = true
)

data class Address(
    val street: String,
    val city: String,
    val country: String
)

data class UserProfile(
    val user: User,
    val address: Address,
    val bio: String = ""
)

fun dataClassDemo() {
    val user1 = User(1L, "mario", "mario@example.com")
    val user2 = User(1L, "mario", "mario@example.com")
    val user3 = User(2L, "ana",   "ana@example.com")

    // equals() is structural — compares field values, not references
    println("user1 == user2: ${user1 == user2}")   // true  (same data)
    println("user1 == user3: ${user1 == user3}")   // false (different data)
    println("user1 === user2: ${user1 === user2}") // false (different objects)

    // toString() is auto-generated and readable
    println(user1)

    // copy() — create a modified copy without touching the original
    // Equivalent to: new User(user1.id, user1.username, newEmail, ...)
    val updatedUser = user1.copy(email = "new@example.com", role = "ADMIN")
    println("original: $user1")
    println("updated:  $updatedUser")

    // Nested copy — updating nested data classes
    val profile = UserProfile(
        user = user1,
        address = Address("Main St 123", "Lima", "Peru"),
        bio = "Backend engineer"
    )
    val movedProfile = profile.copy(
        address = profile.address.copy(city = "Bogotá")
    )
    println("moved to: ${movedProfile.address}")
}

fun main() = dataClassDemo()
