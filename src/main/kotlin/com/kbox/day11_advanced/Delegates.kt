package com.kbox.day11_advanced

import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * Day 11 — Property Delegates
 *
 * 'by' keyword delegates property get/set to another object.
 * Built-in delegates: lazy, observable, vetoable, map
 * You can also write custom delegates.
 *
 * Java has no equivalent — closest is AspectJ or Lombok @Delegate.
 */

// ── Built-in: observable — notified on every change ───────────────────────────
class UserSettings {
    var theme: String by Delegates.observable("LIGHT") { prop, old, new ->
        println("  [observable] ${prop.name}: '$old' → '$new'")
    }

    var fontSize: Int by Delegates.vetoable(14) { _, _, new ->
        // vetoable — reject the change if predicate returns false
        val accepted = new in 8..32
        if (!accepted) println("  [vetoable] fontSize $new rejected — must be 8..32")
        accepted
    }
}

// ── Custom delegate ────────────────────────────────────────────────────────────
class LoggedProperty<T>(private var value: T, private val name: String) :
    ReadWriteProperty<Any?, T> {

    override fun getValue(thisRef: Any?, property: KProperty<*>): T {
        println("  [delegate] getting $name = $value")
        return value
    }

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
        println("  [delegate] setting $name: ${this.value} → $value")
        this.value = value
    }
}

class Server {
    var status: String by LoggedProperty("STOPPED", "status")
    var port: Int by LoggedProperty(8080, "port")
}

// ── Map delegate — store properties in a map ──────────────────────────────────
// Useful for JSON deserialization, dynamic configs
class ApiConfig(map: Map<String, Any?>) {
    val host: String by map
    val port: Int    by map
    val debug: Boolean by map
}

fun delegatesDemo() {
    println("── observable / vetoable ──")
    val settings = UserSettings()
    settings.theme = "DARK"
    settings.theme = "SYSTEM"
    settings.fontSize = 18    // accepted
    settings.fontSize = 100   // rejected

    println()
    println("── custom delegate ──")
    val server = Server()
    server.status   // getter logs
    server.status = "RUNNING"
    server.port = 9090

    println()
    println("── map delegate ──")
    val config = ApiConfig(mapOf(
        "host" to "localhost",
        "port" to 8080,
        "debug" to true
    ))
    println("host=${config.host}, port=${config.port}, debug=${config.debug}")
}

fun main() = delegatesDemo()
