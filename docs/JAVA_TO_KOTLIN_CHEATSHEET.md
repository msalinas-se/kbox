# Java → Kotlin Cheatsheet

## Variables

| Java | Kotlin |
|------|--------|
| `final String s = "hi";` | `val s = "hi"` |
| `String s = "hi";` | `var s = "hi"` |
| `public static final int MAX = 3;` | `const val MAX = 3` |
| `String.format("Hi %s", name)` | `"Hi $name"` |
| `String.format("%d + %d = %d", a, b, a+b)` | `"${a} + ${b} = ${a+b}"` |

## Classes

| Java | Kotlin |
|------|--------|
| `public class Foo { }` | `class Foo` (final by default) |
| `public class Foo extends Bar { }` | `open class Foo : Bar()` |
| `new Foo()` | `Foo()` |
| `public static Foo create() { }` | `companion object { fun create() }` |
| `Singleton.getInstance()` | `object Singleton` |
| Anonymous class | `object : Interface { }` |
| `@Data class` / Record | `data class` |
| `this.field` (constructor body) | primary constructor `val field: Type` |

## Null Safety

| Java | Kotlin |
|------|--------|
| `String s = null;` | `var s: String? = null` |
| `if (s != null) s.length()` | `s?.length` |
| `s != null ? s : "default"` | `s ?: "default"` |
| `Optional.of(x).orElse(y)` | `x ?: y` |
| `(String) obj` | `obj as String` (throws) / `obj as? String` (null) |
| Lateinit injection | `lateinit var field: Type` |
| Lazy field | `val field by lazy { compute() }` |

## Functions

| Java | Kotlin |
|------|--------|
| `void foo() { }` | `fun foo() { }` (returns Unit) |
| `int square(int n) { return n*n; }` | `fun square(n: Int) = n * n` |
| Method overloading | Default parameters |
| `StringUtils.capitalize(s)` | `s.capitalize()` (extension function) |
| `static void util() { }` | Top-level function (no class needed) |

## Collections

| Java | Kotlin |
|------|--------|
| `List.of(1, 2, 3)` | `listOf(1, 2, 3)` |
| `new ArrayList<>()` | `mutableListOf()` |
| `Map.of("k", "v")` | `mapOf("k" to "v")` |
| `list.stream().filter(...)` | `list.filter { }` |
| `stream().map(...)` | `list.map { }` |
| `stream().collect(groupingBy(...))` | `list.groupBy { }` |
| `stream().reduce(...)` | `list.reduce { }` / `list.sumOf { }` |
| Streams (lazy) | `list.asSequence()` |

## Lambdas

| Java | Kotlin |
|------|--------|
| `x -> x * 2` | `{ x -> x * 2 }` |
| `(x, y) -> x + y` | `{ x, y -> x + y }` |
| Single param lambda | `{ it * 2 }` |
| `Function<A, B>` | `(A) -> B` |
| `Predicate<T>` | `(T) -> Boolean` |
| `Consumer<T>` | `(T) -> Unit` |
| `Supplier<T>` | `() -> T` |

## Control Flow

| Java | Kotlin |
|------|--------|
| `switch (x) { case 1: ... }` | `when (x) { 1 -> ... }` |
| No value from switch | `val y = when (x) { ... }` (expression) |
| `instanceof` check + cast | `is String` (smart cast, no explicit cast) |
| for-each | `for (item in list)` |
| `for (int i=0; i<10; i++)` | `for (i in 0 until 10)` |

## Generics

| Java | Kotlin |
|------|--------|
| `<T extends Foo>` | `<T : Foo>` |
| `<? extends T>` | `out T` (covariant) |
| `<? super T>` | `in T` (contravariant) |
| Type erasure (no T at runtime) | `inline fun <reified T>` |

## Coroutines vs Threads

| Java | Kotlin |
|------|--------|
| `Thread.sleep(100)` | `delay(100)` (non-blocking) |
| `CompletableFuture.runAsync { }` | `launch { }` |
| `CompletableFuture.supplyAsync { }` | `async { }` |
| `.get()` (blocking) | `.await()` (suspending) |
| `@Async` | `suspend fun` |
