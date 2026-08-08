# Week 1–2 · Fundamentals

The starting point. Variables, arithmetic operators, type casting, and reading input with `Scanner`.

The single idea that runs through this whole set is **integer vs. floating-point division** — `14 / 3` is `4`, not `4.67`, and knowing when that's the answer you want (splitting pens) versus when it silently ruins your result (calculating an average) is what these programs are actually teaching.

| Level | Program | What it does | Key concept |
|:---:|---|---|---|
| 1 | [`HarryAge`](level-1/HarryAge.java) | Age from birth year and current year | Variable declaration, subtraction |
| 1 | [`PensDivision`](level-1/PensDivision.java) | Pens per student plus the leftovers | `/` and `%` used as a pair |
| 1 | [`ProfitCalculation`](level-1/ProfitCalculation.java) | Profit amount and profit percentage | Explicit `(double)` cast |
| 1 | [`SamAverage`](level-1/SamAverage.java) | Average of three PCM marks | Dividing by `3.0` to force a double |
| 2 | [`Calculator`](level-2/Calculator.java) | All four operations on two inputs | `Scanner.nextDouble()` |
| 2 | [`QuotientReminder`](level-2/QuotientReminder.java) | Quotient and remainder | Integer division |
| 2 | [`SquareSide`](level-2/SquareSide.java) | Side length from perimeter | Rearranging a formula |
| 3 | [`SwapNumbers`](level-3/SwapNumbers.java) | Swaps two values | Three-variable swap with a temp |
| 3 | [`TemperatureConversion`](level-3/TemperatureConversion.java) | Celsius → Fahrenheit | Operator precedence in one expression |

**Worth a second look:** `ProfitCalculation` and `SamAverage` solve the cast problem two different ways — one casts the numerator, the other makes the divisor a literal `3.0`. Both work; the second is cleaner.

```bash
cd level-2
javac Calculator.java
java  Calculator
```
