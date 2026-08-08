# SRM STEP · Java Foundations — Semester 2

> A complete, week-by-week record of my Java lab coursework at SRM Institute of Science and Technology — **41 programs** taken from first assignment to two working console projects, written from scratch and organised the way I'd want to read it back.

<p align="left">
  <img alt="Language" src="https://img.shields.io/badge/Language-Java-orange?style=flat-square&logo=openjdk&logoColor=white">
  <img alt="Programs" src="https://img.shields.io/badge/Programs-41-blue?style=flat-square">
  <img alt="Weeks" src="https://img.shields.io/badge/Weeks-1--7-success?style=flat-square">
  <img alt="Course" src="https://img.shields.io/badge/Course-SRM%20STEP-red?style=flat-square">
  <img alt="License" src="https://img.shields.io/badge/License-MIT-lightgrey?style=flat-square">
</p>

---

## About this repository

This is the consolidated home for my **Semester 2 STEP Java lab work**. It previously lived across seven separate repositories — one per week — which made the actual story impossible to see. Everything now sits in one place, ordered chronologically, so the progression is visible at a glance: variables and operators in Week 1, a playable game loop by Week 7.

Every program here is my own lab submission, kept as written rather than cleaned up in hindsight. Where the early code is verbose or the later code gets tighter, that difference is the point.

**What this demonstrates**

| | |
|---|---|
| **Fundamentals done properly** | Arithmetic, type promotion, integer vs. floating-point division, `Scanner` input, formatted output |
| **Control flow** | Boolean expressions, nested conditionals, `for`/`while` loops, `break`, guard clauses, input validation |
| **Arrays** | Traversal, accumulation, min/max-with-index tracking, frequency counting, digit extraction, bounds handling |
| **Strings** | Manual re-implementation of `length()`, `substring()`, `split()` and `equals()` using only `charAt()` — before using the built-ins |
| **Exceptions** | Deliberately triggering and then handling `NullPointerException` and `IndexOutOfBoundsException` |
| **Applied OOP** | `HashMap`-driven rendering, 2D board state, method decomposition, use-case-driven builds |

---

## Repository map

```
srm-step-java-sem2/
│
├── week-01-02-fundamentals/     Variables, operators, I/O          →  9 programs
├── week-03-04-control-flow/     Conditionals, loops, boolean logic →  10 programs
├── week-05-06-arrays/           1D arrays, traversal, aggregation  →  8 programs
├── week-07-strings-exceptions/  String internals, try/catch        →  9 programs
│
├── projects/                    Console applications
│   ├── hello-app/                 CLI argument handling
│   ├── oops-banner/               ASCII banner renderer (HashMap)
│   └── tic-tac-toe/               2D board, toss logic, move validation
│
└── self-practice/               Work done outside the syllabus
    └── patterns/                  Nested-loop star patterns
```

Each week is split into **`level-1` → `level-2` → `level-3`**, matching the lab's own difficulty tiers. Level 1 is hardcoded or single-input, Level 2 introduces user input and multi-step logic, Level 3 is the reasoning problem of the set.

---

## The progression

| Week | Folder | Focus | Programs | Notable |
|:---:|---|---|:---:|---|
| **1–2** | [`week-01-02-fundamentals`](week-01-02-fundamentals/) | Variables, operators, `Scanner` | 9 | First encounter with `int` vs `double` division |
| **3–4** | [`week-03-04-control-flow`](week-03-04-control-flow/) | Conditionals, loops, boolean logic | 10 | Armstrong, Prime, Leap Year |
| **5–6** | [`week-05-06-arrays`](week-05-06-arrays/) | Single-dimensional arrays | 8 | Second-largest digit in a single pass |
| **7** | [`week-07-strings-exceptions`](week-07-strings-exceptions/) | Strings + exception handling | 9 | Built-in string methods rebuilt by hand |
| **—** | [`projects/`](projects/) | Console applications | 3 | Tic-Tac-Toe, ASCII banner engine |
| **—** | [`self-practice/`](self-practice/) | Extra practice | 2 | Nested-loop patterns |

---

## Program index

### Week 1–2 · Fundamentals
*Variables, arithmetic operators, type casting, `Scanner` input.*

<details open>
<summary><b>9 programs</b></summary>

| Level | Program | What it does |
|:---:|---|---|
| 1 | [`HarryAge`](week-01-02-fundamentals/level-1/HarryAge.java) | Derives age from birth year and current year |
| 1 | [`PensDivision`](week-01-02-fundamentals/level-1/PensDivision.java) | Splits pens among students using `/` and `%` together |
| 1 | [`ProfitCalculation`](week-01-02-fundamentals/level-1/ProfitCalculation.java) | Profit and profit-% — first use of an explicit `(double)` cast |
| 1 | [`SamAverage`](week-01-02-fundamentals/level-1/SamAverage.java) | PCM average, dividing by `3.0` to avoid integer truncation |
| 2 | [`Calculator`](week-01-02-fundamentals/level-2/Calculator.java) | All four arithmetic operations on two user-supplied doubles |
| 2 | [`QuotientReminder`](week-01-02-fundamentals/level-2/QuotientReminder.java) | Quotient and remainder from two integers |
| 2 | [`SquareSide`](week-01-02-fundamentals/level-2/SquareSide.java) | Recovers a square's side length from its perimeter |
| 3 | [`SwapNumbers`](week-01-02-fundamentals/level-3/SwapNumbers.java) | Classic three-variable swap |
| 3 | [`TemperatureConversion`](week-01-02-fundamentals/level-3/TemperatureConversion.java) | Celsius → Fahrenheit, order of operations in a single expression |

</details>

### Week 3–4 · Control Flow
*Boolean expressions, `if`/`else if`/`else`, `for` and `while`, `break`, input guards.*

<details open>
<summary><b>10 programs</b></summary>

| Level | Program | What it does |
|:---:|---|---|
| 1 | [`DivisibleByFive`](week-03-04-control-flow/level-1/DivisibleByFive.java) | Stores the test itself in a `boolean` rather than branching |
| 1 | [`FirstSmallest`](week-03-04-control-flow/level-1/FirstSmallest.java) | Compound `&&` condition across three inputs |
| 1 | [`NaturalNumberSum`](week-03-04-control-flow/level-1/NaturalNumberSum.java) | Sum of *n* naturals via the closed-form `n(n+1)/2` |
| 1 | [`VotingEligibility`](week-03-04-control-flow/level-1/VotingEligibility.java) | Age threshold check |
| 2 | [`FactorsFinder`](week-03-04-control-flow/level-2/FactorsFinder.java) | Every divisor of a number, with a positivity guard |
| 2 | [`FizzBuzz`](week-03-04-control-flow/level-2/FizzBuzz.java) | The classic — ordered so the `&&` case is tested first |
| 2 | [`OddEvenPrinter`](week-03-04-control-flow/level-2/OddEvenPrinter.java) | Labels every number up to *n* as odd or even |
| 3 | [`ArmstrongNumber`](week-03-04-control-flow/level-3/ArmstrongNumber.java) | Digit extraction by `%10` / `/10`, summing cubes |
| 3 | [`LeapYearChecker`](week-03-04-control-flow/level-3/LeapYearChecker.java) | Full Gregorian rule, and rejects years before 1582 |
| 3 | [`PrimeNumberChecker`](week-03-04-control-flow/level-3/PrimeNumberChecker.java) | Trial division to `n/2` with an early `break` |

</details>

### Week 5–6 · Arrays
*Declaration, traversal, accumulation, tracking extremes with their index, bounds safety.*

<details open>
<summary><b>8 programs</b></summary>

| Level | Program | What it does |
|:---:|---|---|
| 1 | [`MultiplicationTable`](week-05-06-arrays/level-1/MultiplicationTable.java) | Computes into an array first, prints second |
| 1 | [`NumberAnalysis`](week-05-06-arrays/level-1/NumberAnalysis.java) | Classifies 5 inputs, then compares first vs. last element |
| 1 | [`NumberStorageSum`](week-05-06-arrays/level-1/NumberStorageSum.java) | Sentinel-controlled `while(true)` with a capacity check |
| 1 | [`VotingEligibility`](week-05-06-arrays/level-1/VotingEligibility.java) | The Week 3 problem, rewritten across 10 stored ages |
| 2 | [`EmployeeBonus`](week-05-06-arrays/level-2/EmployeeBonus.java) | Four parallel arrays, tiered bonus rules, payroll totals |
| 2 | [`FriendsAnalysis`](week-05-06-arrays/level-2/FriendsAnalysis.java) | Finds youngest and tallest by tracking the *index*, not the value |
| 2 | [`LargestSecondDigit`](week-05-06-arrays/level-2/LargestSecondDigit.java) | Largest and second-largest digit in one pass, duplicates handled |
| 3 | [`DigitFrequency`](week-05-06-arrays/level-3/DigitFrequency.java) | A 10-slot array used as a counting table |

</details>

### Week 7 · Strings & Exceptions
*The theme of this week: rebuild the standard library method, then check your answer against it.*

<details open>
<summary><b>9 programs</b></summary>

| Level | Program | What it does |
|:---:|---|---|
| 1 | [`CharacterOccurrences`](week-07-strings-exceptions/level-1/CharacterOccurrences.java) | Two-pass scan — count first to size the array, then fill it |
| 1 | [`ExceptionDemo`](week-07-strings-exceptions/level-1/ExceptionDemo.java) | Triggers a `NullPointerException`, then catches the same one |
| 1 | [`StringCompare`](week-07-strings-exceptions/level-1/StringCompare.java) | Manual `equals()` via `charAt()`, verified against the real one |
| 1 | [`SubstringManual`](week-07-strings-exceptions/level-1/SubstringManual.java) | Manual `substring()`, verified against the real one |
| 2 | [`StringAnalyzer`](week-07-strings-exceptions/level-2/StringAnalyzer.java) | Single pass counting vowels, consonants and digits |
| 2 | [`StringLengthManual`](week-07-strings-exceptions/level-2/StringLengthManual.java) | Finds length by walking until `IndexOutOfBoundsException` fires |
| 2 | [`StringSplitManual`](week-07-strings-exceptions/level-2/StringSplitManual.java) | Manual `split()` — counts delimiters to size the result array |
| 3 | [`CharacterFrequency`](week-07-strings-exceptions/level-3/CharacterFrequency.java) | 256-slot ASCII frequency table, zeroed after printing to avoid repeats |
| 3 | [`PalindromeCheck`](week-07-strings-exceptions/level-3/PalindromeCheck.java) | Two-pointer check converging from both ends |

</details>

---

## Console projects

Three applications built incrementally against numbered use cases (`UC1`, `UC2`, …), each one adding a capability on top of the last.

### 🎮 [Tic-Tac-Toe](projects/tic-tac-toe/)
A console Tic-Tac-Toe built up through five use cases: 3×3 board creation and rendering, a randomised toss that assigns `X`/`O`, slot input, mapping a 1–9 slot onto `[row][col]` with `(slot-1)/3` and `(slot-1)%3`, and move validation for both bounds and occupancy.

### 🎨 [OOPS Banner](projects/oops-banner/)
Renders the word `OOPS` as large ASCII-art. Each letter is a `String[]` of seven rows held in a `HashMap<Character, String[]>`; the renderer walks row-by-row across every character and appends with `StringBuilder`. Adding a new letter means adding a map entry — no change to the rendering logic.

### 👋 [HelloApp](projects/hello-app/)
The starting point of the whole course. Prints `Hello, World!` with no arguments, or greets every name passed on the command line, joined with `String.join()`.

---

## Running any program

No build tool, no dependencies — every file compiles standalone with the JDK.

```bash
# From the repository root
cd week-03-04-control-flow/level-3
javac ArmstrongNumber.java
java  ArmstrongNumber
```

```bash
# HelloApp takes command-line arguments
cd projects/hello-app
javac HelloApp.java
java  HelloApp Mohith Ananya
# → Hello, Mohith, Ananya!
```

**Requirements:** JDK 8 or newer (`java -version` to check).
Programs that read input use `Scanner`, so run them from a real terminal rather than a non-interactive runner.

---

## House style

A few conventions hold across the repository:

- **Validate before computing.** Negative ages, non-positive counts and empty input are rejected up front rather than producing nonsense output.
- **Compute, then print.** Especially in the array weeks — results are stored first and displayed in a separate loop.
- **Close what you open.** Every `Scanner` is closed before `main` returns.
- **Manual first, built-in second.** In Week 7, the hand-written method and the standard-library method are printed side by side so they can be compared directly.
- **Comments explain intent, not syntax.** They mark *why* a guard or a cast is there.

---

## Related

| Repository | Description |
|---|---|
| [srm-step-java-sem3](https://github.com/Mohith535/srm-step-java-sem3) | Semester 3 — string manipulation, validation and parsing problems (in progress) |

---

<div align="left">

**K Mohith Kannan** · SRM Institute of Science and Technology
[GitHub](https://github.com/Mohith535) · Released under the [MIT License](LICENSE)

</div>
