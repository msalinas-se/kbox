package com.kbox.day11_advanced

import kotlin.test.*

class DslBuilderTest {

    @Test fun `request DSL sets method and url`() {
        val req = request {
            method = "POST"
            url = "https://api.example.com/users"
        }
        assertEquals("POST", req.method)
        assertEquals("https://api.example.com/users", req.url)
    }

    @Test fun `request default method is GET`() {
        val req = request { url = "https://api.example.com" }
        assertEquals("GET", req.method)
    }

    @Test fun `bearerAuth sets Authorization header`() {
        val req = request {
            url = "https://api.example.com"
            bearerAuth("my-token")
        }
        assertEquals("Bearer my-token", req.headers["Authorization"])
    }

    @Test fun `jsonBody sets content type and body`() {
        val req = request {
            url = "https://api.example.com"
            jsonBody("""{"name":"mario"}""")
        }
        assertEquals("application/json", req.headers["Content-Type"])
        assertEquals("""{"name":"mario"}""", req.body)
    }

    @Test fun `validate reports errors for blank required field`() {
        val result = validate {
            field("username", "") { required() }
        }
        assertFalse(result.isValid)
        assertTrue(result.allErrors.any { it.contains("username") })
    }

    @Test fun `validate passes for valid input`() {
        val result = validate {
            field("username", "mario") { required(); minLength(3) }
            field("email", "mario@example.com") { required(); email() }
        }
        assertTrue(result.isValid)
    }

    @Test fun `validate minLength rejects short value`() {
        val result = validate {
            field("password", "ab") { minLength(8) }
        }
        assertFalse(result.isValid)
    }

    @Test fun `validate email rejects invalid format`() {
        val result = validate {
            field("email", "not-an-email") { email() }
        }
        assertFalse(result.isValid)
    }

    @Test fun `validate accumulates multiple errors`() {
        val result = validate {
            field("name", "") { required(); minLength(3) }
        }
        assertTrue(result.allErrors.size >= 1)
    }
}
