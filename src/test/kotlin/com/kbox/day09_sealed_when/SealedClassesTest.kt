package com.kbox.day09_sealed_when

import kotlin.test.*

class SealedClassesTest {

    @Test fun `Success result produces correct message`() {
        val result = PaymentResult.Success("TXN-1", 100.0)
        val msg = processPaymentResult(result)
        assertTrue(msg.contains("TXN-1"))
        assertTrue(msg.contains("100.0"))
    }

    @Test fun `Failure result produces correct message`() {
        val result = PaymentResult.Failure("ERR", "Declined")
        val msg = processPaymentResult(result)
        assertTrue(msg.contains("ERR"))
        assertTrue(msg.contains("Declined"))
    }

    @Test fun `Pending result produces pending message`() {
        val msg = processPaymentResult(PaymentResult.Pending)
        assertTrue(msg.contains("pending"))
    }

    @Test fun `Retry result includes seconds`() {
        val result = PaymentResult.Retry("Busy", 10)
        val msg = processPaymentResult(result)
        assertTrue(msg.contains("10"))
    }

    @Test fun `UiState Loading renders spinner`() =
        assertEquals("Spinner visible", renderState(UiState.Loading))

    @Test fun `UiState Success renders data`() {
        val msg = renderState(UiState.Success("hello"))
        assertTrue(msg.contains("hello"))
    }

    @Test fun `UiState Error renders message`() {
        val msg = renderState(UiState.Error("Not found"))
        assertTrue(msg.contains("Not found"))
    }

    @Test fun `NetworkError Timeout description`() {
        val desc = describeError(NetworkError.Timeout)
        assertTrue(desc.contains("timed out"))
    }

    @Test fun `NetworkError HttpError includes status code`() {
        val desc = describeError(NetworkError.HttpError(500))
        assertTrue(desc.contains("500"))
    }
}
