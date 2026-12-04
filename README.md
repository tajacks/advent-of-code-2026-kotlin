# advent-of-code-2026-kotlin

Personal Kotlin solutions for [Advent of Code](https://adventofcode.com) 2026, run and verified with JUnit 5 via the Kotlin CLI (`./kotlin`).

## Adding a new day

1. Put the puzzle input in `resources/Day04.txt` (gitignored).
2. Create `src/Day04.kt` (or use the `Advent of Code.kt` IntelliJ template):
   ```kotlin
   object Day04 {
       fun part1(input: List<String>): Int = TODO()
       fun part2(input: List<String>): Int = TODO()
   }
   ```
3. Create `test/Day04Test.kt` (or use the `Advent of Code Test.kt` IntelliJ template) to test samples and run the puzzle input with `solve(...)`.

## Running tests

Run any `@Test` or test class from the IntelliJ gutter, or use the CLI:

```bash
./kotlin test                                   # all tests
./kotlin test --include-classes=Day02Test       # one day
./kotlin test --include-test="Day02Test.part 1" # one test
```
