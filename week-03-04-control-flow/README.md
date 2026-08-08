# Week 3–4 · Control Flow

Boolean logic, conditionals, and loops — the week where programs stop being straight lines.

Level 1 stores conditions in `boolean` variables instead of branching immediately, which is a habit worth forming early: `boolean isDivisible = (number % 5 == 0);` reads better than burying the test inside an `if`. Level 3 is where the real reasoning problems live.

| Level | Program | What it does | Key concept |
|:---:|---|---|---|
| 1 | [`DivisibleByFive`](level-1/DivisibleByFive.java) | Checks divisibility by 5 | Condition stored as a `boolean` |
| 1 | [`FirstSmallest`](level-1/FirstSmallest.java) | Is input 1 the smallest of three? | Compound `&&` condition |
| 1 | [`NaturalNumberSum`](level-1/NaturalNumberSum.java) | Sum of the first *n* naturals | Closed-form `n(n+1)/2` — no loop needed |
| 1 | [`VotingEligibility`](level-1/VotingEligibility.java) | Age ≥ 18 check | `if`/`else` |
| 2 | [`FactorsFinder`](level-2/FactorsFinder.java) | Prints every divisor | `for` loop with a `%` test |
| 2 | [`FizzBuzz`](level-2/FizzBuzz.java) | The classic Fizz/Buzz/FizzBuzz | `else if` chain ordering |
| 2 | [`OddEvenPrinter`](level-2/OddEvenPrinter.java) | Labels 1..*n* odd or even | Loop + conditional |
| 3 | [`ArmstrongNumber`](level-3/ArmstrongNumber.java) | Is the sum of digit-cubes equal to the number? | Digit extraction via `%10` and `/10` |
| 3 | [`LeapYearChecker`](level-3/LeapYearChecker.java) | Full leap-year rule | Nested `&&` / `\|\|`, calendar guard |
| 3 | [`PrimeNumberChecker`](level-3/PrimeNumberChecker.java) | Primality test | Early `break` on first divisor |

**Worth a second look:**

- **`FizzBuzz`** — the `i % 3 == 0 && i % 5 == 0` case *must* come first. Reorder the chain and every multiple of 15 prints `Fizz` instead. It's the whole trick of the problem.
- **`LeapYearChecker`** — rejects years before 1582 rather than returning a confidently wrong answer. The Gregorian calendar didn't exist yet, so the rule doesn't apply.
- **`PrimeNumberChecker`** — stops at `n/2` and breaks on the first divisor found, instead of testing all the way to `n`.

```bash
cd level-3
javac ArmstrongNumber.java
java  ArmstrongNumber
```
