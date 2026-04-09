# kbox

Kotlin fundamentals — hands-on, test-driven, built for Java developers.

11 modules covering the full language from `val`/`var` to coroutines and DSL builders. Each concept is mapped to its Java equivalent so you learn Kotlin by building on what you already know.

---

## Stack

![Kotlin](https://img.shields.io/badge/Kotlin_2.0-7F52FF?style=flat&logo=kotlin&logoColor=white)
![JUnit5](https://img.shields.io/badge/JUnit_5-25A162?style=flat&logo=junit5&logoColor=white)
![Coroutines](https://img.shields.io/badge/Coroutines-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle_KTS-02303A?style=flat&logo=gradle&logoColor=white)

---

## Modules

| Day | Topic | Key feature |
|-----|-------|-------------|
| 01 | [Variables & Types](src/main/kotlin/com/kbox/day01_basics/) | `val`/`var`, type inference, string templates, ranges |
| 02 | [Functions](src/main/kotlin/com/kbox/day02_functions/) | Default params, named args, infix, local functions |
| 03 | [OOP](src/main/kotlin/com/kbox/day03_oop/) | `open`/`final`, `object`, `companion object`, interfaces |
| 04 | [Data Classes](src/main/kotlin/com/kbox/day04_data_classes/) | `copy()`, structural equality, destructuring |
| 05 | [Null Safety ⭐](src/main/kotlin/com/kbox/day05_null_safety/) | `?.`, `?:`, `!!`, `lateinit`, `by lazy` |
| 06 | [Collections](src/main/kotlin/com/kbox/day06_collections/) | Immutable by default, `groupBy`, `partition`, Sequences |
| 07 | [Lambdas & HOF](src/main/kotlin/com/kbox/day07_lambdas/) | Trailing lambda, `it`, function types, `inline` |
| 08 | [Extensions](src/main/kotlin/com/kbox/day08_extensions/) | Extension functions, `let`/`run`/`apply`/`also`/`with` |
| 09 | [Sealed + when](src/main/kotlin/com/kbox/day09_sealed_when/) | Exhaustive `when`, smart casts, sealed hierarchies |
| 10 | [Coroutines](src/main/kotlin/com/kbox/day10_coroutines/) | `suspend`, `launch`, `async/await`, structured concurrency |
| 11 | [Advanced](src/main/kotlin/com/kbox/day11_advanced/) | `reified`, delegates `by`, DSL builders |

---

## Run

```bash
# All tests
./gradlew test

# Test report
open build/reports/tests/test/index.html
```

---

## Quick Reference

→ [Java to Kotlin Cheatsheet](docs/JAVA_TO_KOTLIN_CHEATSHEET.md)
