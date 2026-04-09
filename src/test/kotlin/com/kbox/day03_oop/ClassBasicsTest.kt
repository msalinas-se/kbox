package com.kbox.day03_oop

import kotlin.test.*

class ClassBasicsTest {

    @Test fun `BankAccount initializes correctly`() {
        val acc = BankAccount("ACC-1", "Mario", 100.0)
        assertEquals("ACC-1", acc.id)
        assertEquals("Mario", acc.owner)
        assertEquals(100.0, acc.getBalance())
    }

    @Test fun `deposit increases balance`() {
        val acc = BankAccount("ACC-1", "Mario", 0.0)
        acc.deposit(200.0)
        assertEquals(200.0, acc.getBalance())
    }

    @Test fun `withdraw decreases balance`() {
        val acc = BankAccount("ACC-1", "Mario", 500.0)
        acc.withdraw(100.0)
        assertEquals(400.0, acc.getBalance())
    }

    @Test fun `withdraw throws when insufficient funds`() {
        val acc = BankAccount("ACC-1", "Mario", 50.0)
        assertFailsWith<IllegalArgumentException> { acc.withdraw(100.0) }
    }

    @Test fun `deposit throws for negative amount`() {
        val acc = BankAccount("ACC-1", "Mario", 50.0)
        assertFailsWith<IllegalArgumentException> { acc.deposit(-10.0) }
    }

    @Test fun `isVip is false below threshold`() {
        val acc = BankAccount("ACC-1", "Mario", 5_000.0)
        assertFalse(acc.isVip)
    }

    @Test fun `isVip is true above threshold`() {
        val acc = BankAccount("ACC-1", "Mario", 15_000.0)
        assertTrue(acc.isVip)
    }

    @Test fun `blank id throws`() {
        assertFailsWith<IllegalArgumentException> { BankAccount("", "Mario") }
    }
}
