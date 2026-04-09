package com.kbox.day05_null_safety

import kotlin.test.*

class NullSafetyTest {

    @Test fun `safe call returns null when receiver is null`() {
        val customer = Customer("Ana", null)
        val city: String? = customer.address?.city
        assertNull(city)
    }

    @Test fun `safe call returns value when receiver is not null`() {
        val customer = Customer("Mario", Address("Lima", "15001"))
        val city = customer.address?.city
        assertEquals("Lima", city)
    }

    @Test fun `elvis provides default when null`() {
        val customer = Customer("Ana", null)
        val city = customer.address?.city ?: "Unknown"
        assertEquals("Unknown", city)
    }

    @Test fun `safe cast returns null for wrong type`() {
        val any: Any = "Hello"
        val asInt: Int? = any as? Int
        assertNull(asInt)
    }

    @Test fun `safe cast returns value for correct type`() {
        val any: Any = "Hello"
        val asString: String? = any as? String
        assertEquals("Hello", asString)
    }

    @Test fun `lateinit isInitialized returns false before init`() {
        val service = UserService()
        assertFalse(service.isInitialized())
    }

    @Test fun `lateinit isInitialized returns true after init`() {
        val service = UserService()
        service.repository = "TestRepo"
        assertTrue(service.isInitialized())
    }

    @Test fun `ProductRepository returns null for unknown id`() {
        val product = ProductRepository.findById(999L)
        assertNull(product)
    }

    @Test fun `ProductRepository returns product for known id`() {
        val product = ProductRepository.findById(1L)
        assertNotNull(product)
        assertEquals("Laptop", product.name)
    }

    @Test fun `takeIf returns null when predicate fails`() {
        val expensive = ProductRepository.findById(1L)?.takeIf { it.price < 10.0 }
        assertNull(expensive)
    }

    @Test fun `takeIf returns value when predicate passes`() {
        val cheap = ProductRepository.findById(2L)?.takeIf { it.price < 50.0 }
        assertNotNull(cheap)
        assertEquals("Mouse", cheap.name)
    }
}
