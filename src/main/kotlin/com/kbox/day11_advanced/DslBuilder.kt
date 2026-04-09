package com.kbox.day11_advanced

/**
 * Day 11 — DSL Builders
 *
 * Kotlin DSLs use "lambdas with receivers" — a lambda where 'this' is set to a specific object.
 * This is how Gradle (Kotlin DSL), Ktor, Exposed, and kotlinx.html work.
 *
 * Syntax: fun T.block(init: ReceiverType.() -> Unit): T
 *
 * Java has no equivalent — you'd use verbose builder pattern with method chaining.
 */

// ── HTTP Request DSL ──────────────────────────────────────────────────────────
data class HttpRequest(
    val method: String,
    val url: String,
    val headers: Map<String, String>,
    val body: String?
)

class HttpRequestBuilder {
    var method: String = "GET"
    var url: String = ""
    private val headers = mutableMapOf<String, String>()
    var body: String? = null

    fun header(name: String, value: String) { headers[name] = value }
    fun bearerAuth(token: String) = header("Authorization", "Bearer $token")
    fun contentType(type: String) = header("Content-Type", type)
    fun jsonBody(json: String) { contentType("application/json"); body = json }

    fun build() = HttpRequest(method, url, headers.toMap(), body)
}

// DSL entry point — lambda with receiver on HttpRequestBuilder
fun request(init: HttpRequestBuilder.() -> Unit): HttpRequest =
    HttpRequestBuilder().apply(init).build()

// ── Validation DSL ────────────────────────────────────────────────────────────
class ValidationScope(val fieldName: String, val value: String?) {
    val errors = mutableListOf<String>()

    fun required() { if (value.isNullOrBlank()) errors += "$fieldName is required" }
    fun minLength(n: Int) { if ((value?.length ?: 0) < n) errors += "$fieldName must be at least $n chars" }
    fun maxLength(n: Int) { if ((value?.length ?: 0) > n) errors += "$fieldName must be at most $n chars" }
    fun matches(regex: Regex) { if (value != null && !regex.matches(value)) errors += "$fieldName has invalid format" }
    fun email() = matches(Regex("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}"))
}

class FormValidator {
    val allErrors = mutableListOf<String>()

    fun field(name: String, value: String?, init: ValidationScope.() -> Unit) {
        val scope = ValidationScope(name, value).apply(init)
        allErrors += scope.errors
    }

    val isValid get() = allErrors.isEmpty()
}

fun validate(init: FormValidator.() -> Unit): FormValidator =
    FormValidator().apply(init)

fun dslBuilderDemo() {
    println("── HTTP Request DSL ──")
    val req = request {
        method = "POST"
        url = "https://api.example.com/users"
        bearerAuth("my-token-123")
        jsonBody("""{"username":"mario","email":"mario@example.com"}""")
    }
    println("$req")
    println()

    // GET request
    val getReq = request {
        url = "https://api.example.com/users/1"
        header("Accept", "application/json")
    }
    println("$getReq")
    println()

    println("── Validation DSL ──")
    val result = validate {
        field("username", "  ") {
            required()
            minLength(3)
            maxLength(20)
        }
        field("email", "not-an-email") {
            required()
            email()
        }
        field("password", "abc") {
            required()
            minLength(8)
        }
    }

    if (result.isValid) {
        println("✓ All fields valid")
    } else {
        result.allErrors.forEach { println("✗ $it") }
    }

    println()
    println("── Valid form ──")
    val ok = validate {
        field("username", "mario") { required(); minLength(3) }
        field("email", "mario@example.com") { required(); email() }
    }
    println("isValid: ${ok.isValid}")
}

fun main() = dslBuilderDemo()
