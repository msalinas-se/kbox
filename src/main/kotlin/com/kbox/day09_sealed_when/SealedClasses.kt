package com.kbox.day09_sealed_when

/**
 * Day 09 — Sealed Classes & when
 *
 * Sealed class: a restricted class hierarchy where all subclasses
 * are defined in the same file. The compiler knows ALL possible subtypes.
 *
 * This enables EXHAUSTIVE when expressions — like Java 21 sealed classes
 * + switch pattern matching, but with cleaner syntax.
 *
 * Common uses: Result types, domain events, state machines, UI states.
 */

// ── Payment domain ────────────────────────────────────────────────────────────
sealed class PaymentResult {
    data class Success(val transactionId: String, val amount: Double) : PaymentResult()
    data class Failure(val code: String, val message: String) : PaymentResult()
    data object Pending : PaymentResult()         // singleton subtype
    data class Retry(val reason: String, val retryAfterSeconds: Int) : PaymentResult()
}

fun processPaymentResult(result: PaymentResult): String =
    when (result) {
        is PaymentResult.Success -> "✓ Paid ${result.amount} | TXN: ${result.transactionId}"
        is PaymentResult.Failure -> "✗ Failed [${result.code}]: ${result.message}"
        is PaymentResult.Pending -> "⏳ Payment is pending"
        is PaymentResult.Retry   -> "↻ Retry in ${result.retryAfterSeconds}s: ${result.reason}"
        // No else needed — compiler verifies all subtypes are handled
    }

// ── UI State pattern (common in Android / multiplatform) ─────────────────────
sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String, val cause: Throwable? = null) : UiState<Nothing>()
}

fun <T> renderState(state: UiState<T>): String = when (state) {
    is UiState.Loading      -> "Spinner visible"
    is UiState.Success      -> "Data: ${state.data}"
    is UiState.Error        -> "Error: ${state.message}"
}

// ── Sealed interface (Kotlin 1.5+) ───────────────────────────────────────────
// Same as sealed class but allows implementations to be data classes
// that can also extend other classes
sealed interface NetworkError {
    data object Timeout : NetworkError
    data object NoInternet : NetworkError
    data class HttpError(val statusCode: Int) : NetworkError
    data class Unknown(val cause: Throwable) : NetworkError
}

fun describeError(error: NetworkError): String = when (error) {
    NetworkError.Timeout       -> "Request timed out, please retry"
    NetworkError.NoInternet    -> "Check your internet connection"
    is NetworkError.HttpError  -> "Server returned ${error.statusCode}"
    is NetworkError.Unknown    -> "Unexpected error: ${error.cause.message}"
}

fun main() {
    val results = listOf(
        PaymentResult.Success("TXN-001", 150.00),
        PaymentResult.Failure("INSUFFICIENT_FUNDS", "Balance too low"),
        PaymentResult.Pending,
        PaymentResult.Retry("Gateway busy", 5)
    )
    results.forEach { println(processPaymentResult(it)) }

    println()
    println(renderState(UiState.Loading))
    println(renderState(UiState.Success(listOf("item1", "item2"))))
    println(renderState(UiState.Error("Not found")))

    println()
    val errors: List<NetworkError> = listOf(
        NetworkError.Timeout,
        NetworkError.HttpError(404),
        NetworkError.Unknown(RuntimeException("boom"))
    )
    errors.forEach { println(describeError(it)) }
}
