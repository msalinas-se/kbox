package com.kbox.day04_data_classes

import kotlin.test.*

class DataClassesTest {

    @Test fun `data class equality is structural`() {
        val u1 = User(1L, "mario", "mario@example.com")
        val u2 = User(1L, "mario", "mario@example.com")
        assertEquals(u1, u2)
        assertNotSame(u1, u2)  // different objects
    }

    @Test fun `data class inequality when fields differ`() {
        val u1 = User(1L, "mario", "mario@example.com")
        val u2 = User(2L, "ana",   "ana@example.com")
        assertNotEquals(u1, u2)
    }

    @Test fun `copy creates a modified clone`() {
        val user = User(1L, "mario", "mario@example.com")
        val updated = user.copy(email = "new@example.com", role = "ADMIN")
        assertEquals("mario@example.com", user.email)  // original unchanged
        assertEquals("new@example.com", updated.email)
        assertEquals("ADMIN", updated.role)
        assertEquals(user.id, updated.id)
    }

    @Test fun `default role is USER`() {
        val user = User(1L, "mario", "mario@example.com")
        assertEquals("USER", user.role)
    }

    @Test fun `destructuring unpacks fields in order`() {
        val point = Point(10, 20)
        val (x, y) = point
        assertEquals(10, x)
        assertEquals(20, y)
    }

    @Test fun `getMinMax returns correct pair`() {
        val (min, max) = getMinMax(listOf(3, 1, 4, 1, 5, 9))
        assertEquals(1, min)
        assertEquals(9, max)
    }
}
