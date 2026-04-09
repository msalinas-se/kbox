package com.kbox.day08_extensions

/**
 * Day 08 — Scope Functions: let, run, apply, also, with
 *
 * These are extension functions that run a block on an object.
 * They differ in: how you access the object (it vs this) and what they return.
 *
 * Quick reference:
 * ┌──────────┬──────────────┬────────────────────┬──────────────────────────┐
 * │ Function │ Object ref   │ Returns            │ Primary use case         │
 * ├──────────┼──────────────┼────────────────────┼──────────────────────────┤
 * │ let      │ it           │ Lambda result      │ Null checks, transform   │
 * │ run      │ this         │ Lambda result      │ Compute from object      │
 * │ apply    │ this         │ The object itself  │ Builder/configuration    │
 * │ also     │ it           │ The object itself  │ Side effects (logging)   │
 * │ with     │ this         │ Lambda result      │ Group calls on object    │
 * └──────────┴──────────────┴────────────────────┴──────────────────────────┘
 */

data class Config(
    var host: String = "",
    var port: Int = 0,
    var timeout: Int = 30,
    var retries: Int = 3
)

class HttpClient(val config: Config)

fun scopeFunctionsDemo() {
    // ── apply — builder pattern ────────────────────────────────────────────────
    // Returns the object itself. 'this' = the object.
    // Equivalent to Java builder pattern but without a separate Builder class.
    val config = Config().apply {
        host = "api.example.com"
        port = 8080
        timeout = 60
        retries = 5
    }
    println("apply: $config")

    // ── also — side effects (logging, validation) ──────────────────────────────
    // Returns the object itself. 'it' = the object.
    // Keeps the chain going while doing something "extra".
    val client = HttpClient(config)
        .also { println("also: created client with host=${it.config.host}") }
        .also { println("also: client ready") }
    println("client: $client")

    // ── let — null safety and transformation ──────────────────────────────────
    // Returns the lambda result. 'it' = the object.
    val username: String? = "  mario  "
    val normalized = username
        ?.let { it.trim() }
        ?.let { it.uppercase() }
        ?.let { "USER_$it" }
    println("let: $normalized")

    val nullUser: String? = null
    val fallback = nullUser?.let { "USER_$it" } ?: "ANONYMOUS"
    println("let null: $fallback")

    // ── run — compute something from the object ────────────────────────────────
    // Returns the lambda result. 'this' = the object.
    val isValid = config.run {
        host.isNotBlank() && port in 1..65535 && timeout > 0
    }
    println("run (valid config): $isValid")

    // ── with — group multiple calls (non-extension) ────────────────────────────
    // Returns the lambda result. 'this' = the object.
    // Can't chain it (not an extension), useful when object is already not-null.
    val summary = with(config) {
        "Config: $host:$port (timeout=${timeout}s, retries=$retries)"
    }
    println("with: $summary")
}

fun main() = scopeFunctionsDemo()
