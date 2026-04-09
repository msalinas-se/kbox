package com.kbox.day08_extensions

import kotlin.test.*

class ExtensionFunctionsTest {

    @Test fun `isPalindrome true for palindrome`() = assertTrue("racecar".isPalindrome())

    @Test fun `isPalindrome false for non-palindrome`() = assertFalse("hello".isPalindrome())

    @Test fun `toSlug converts correctly`() {
        assertEquals("hello-world-2024", "Hello World! 2024".toSlug())
    }

    @Test fun `truncate shortens long string`() {
        assertEquals("The quick...", "The quick brown fox".truncate(12))
    }

    @Test fun `truncate keeps short string unchanged`() {
        assertEquals("Hi", "Hi".truncate(10))
    }

    @Test fun `wordCount on blank string is 0`() = assertEquals(0, "   ".wordCount)

    @Test fun `wordCount on normal string`() = assertEquals(3, "hello world foo".wordCount)

    @Test fun `secondOrNull on list with 2+ elements`() =
        assertEquals(2, listOf(1, 2, 3).secondOrNull())

    @Test fun `secondOrNull on single-element list is null`() =
        assertNull(listOf(1).secondOrNull())

    @Test fun `rotateLeft shifts correctly`() =
        assertEquals(listOf(3,4,5,1,2), listOf(1,2,3,4,5).rotateLeft(2))

    @Test fun `median of odd-sized list`() =
        assertEquals(5.0, listOf(1,3,5,7,9).median())

    @Test fun `median of even-sized list`() =
        assertEquals(3.5, listOf(1,2,5,6).median())

    @Test fun `Money plus sums amounts`() {
        val result = Money(100.0, "USD") + Money(50.0, "USD")
        assertEquals(Money(150.0, "USD"), result)
    }

    @Test fun `Money isZero`() {
        assertTrue(Money(0.0, "USD").isZero())
        assertFalse(Money(1.0, "USD").isZero())
    }
}
