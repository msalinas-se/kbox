package com.kbox.day03_oop

/**
 * Day 03 — Interfaces & Inheritance
 *
 * Kotlin interfaces:
 *   - Can have default implementations (like Java 8+)
 *   - Can have abstract properties (Java interfaces cannot have state)
 *   - Classes are final by default — use 'open' to allow subclassing
 */

interface Printable {
    val label: String          // abstract property — implementors must provide it

    fun print() = println("[$label]")   // default implementation

    fun printFormatted(format: String) = println(format.replace("{label}", label))
}

interface Serializable {
    fun serialize(): String
}

// Multiple interface implementation (same as Java)
open class Document(
    override val label: String,
    val content: String
) : Printable, Serializable {

    override fun serialize() = """{"label":"$label","content":"$content"}"""

    // 'open' allows subclasses to override — by default methods are final
    open fun summary() = "$label: ${content.take(50)}"
}

// Inheritance — must use 'open' on parent, 'override' on child
class Invoice(
    label: String,
    content: String,
    val amount: Double
) : Document(label, content) {

    override fun summary() = "INVOICE $label: $$amount"

    override fun serialize() =
        """{"label":"$label","amount":$amount,"content":"$content"}"""
}

fun main() {
    val doc = Document("README", "This is the project documentation.")
    doc.print()
    doc.printFormatted("Document: {label}")
    println(doc.serialize())
    println(doc.summary())

    println()

    val invoice = Invoice("INV-001", "Services rendered", 1500.00)
    invoice.print()          // inherited default
    println(invoice.summary())
    println(invoice.serialize())

    // Polymorphism
    val items: List<Printable> = listOf(doc, invoice)
    items.forEach { it.print() }
}
