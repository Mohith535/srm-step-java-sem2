# Week 5–6 · Arrays

Single-dimensional arrays: declaring them, filling them, walking them, and aggregating what's inside.

The pattern that shows up repeatedly here is **compute into the array first, print in a second loop**. It separates the calculation from the display and makes both easier to check.

| Level | Program | What it does | Key concept |
|:---:|---|---|---|
| 1 | [`MultiplicationTable`](level-1/MultiplicationTable.java) | Table of 1–10 for any number | Store, then display |
| 1 | [`NumberAnalysis`](level-1/NumberAnalysis.java) | Classifies 5 numbers, compares ends | Positive/negative/zero + odd/even |
| 1 | [`NumberStorageSum`](level-1/NumberStorageSum.java) | Reads until a sentinel, then sums | `while(true)` + `break`, capacity check |
| 1 | [`VotingEligibility`](level-1/VotingEligibility.java) | Eligibility across 10 stored ages | Same problem as Week 3, now array-backed |
| 2 | [`EmployeeBonus`](level-2/EmployeeBonus.java) | Tiered bonuses and payroll totals | Four parallel arrays |
| 2 | [`FriendsAnalysis`](level-2/FriendsAnalysis.java) | Youngest and tallest of three friends | Tracking the *index* of the extreme |
| 2 | [`LargestSecondDigit`](level-2/LargestSecondDigit.java) | Largest and second-largest digit | Single-pass two-variable tracking |
| 3 | [`DigitFrequency`](level-3/DigitFrequency.java) | How often each digit 0–9 appears | Array as a counting table |

**Worth a second look:**

- **`FriendsAnalysis`** tracks `minAgeIndex` rather than `minAge`. Keeping the index means you can still recover the *name* at that position — storing the value alone loses that link. This is the reusable idea of the week.
- **`LargestSecondDigit`** handles the case where every digit is identical (`5555`) — `secondLargest` stays at `Integer.MIN_VALUE` and the program reports that no second-largest exists instead of printing a garbage sentinel.
- **`DigitFrequency`** uses the digit itself as the array index (`frequency[digit]++`). No searching, no comparisons — direct addressing.
- **`NumberStorageSum`** checks `index == numbers.length` before writing, so a user entering an eleventh number gets a clean message instead of an `ArrayIndexOutOfBoundsException`.

```bash
cd level-2
javac FriendsAnalysis.java
java  FriendsAnalysis
```
