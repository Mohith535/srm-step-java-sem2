# Week 7 · Strings & Exceptions

The most interesting week of the semester. The brief was: **don't call the built-in method — rebuild it, then check your version against the real one.**

So `length()`, `substring()`, `split()` and `equals()` all get written by hand using nothing but `charAt()`, and several programs print the manual result and the standard-library result side by side. Doing it this way makes it obvious why `substring(start, end)` is end-exclusive and why splitting on spaces needs `spaceCount + 1` slots rather than `spaceCount`.

| Level | Program | What it does | Key concept |
|:---:|---|---|---|
| 1 | [`CharacterOccurrences`](level-1/CharacterOccurrences.java) | Every index where a character appears | Two-pass: count to size, then fill |
| 1 | [`ExceptionDemo`](level-1/ExceptionDemo.java) | Causes and then handles an NPE | `try`/`catch`, `getMessage()` |
| 1 | [`StringCompare`](level-1/StringCompare.java) | Manual `equals()` | Length guard, then char-by-char |
| 1 | [`SubstringManual`](level-1/SubstringManual.java) | Manual `substring()` | End-exclusive loop bound |
| 2 | [`StringAnalyzer`](level-2/StringAnalyzer.java) | Counts vowels, consonants, digits | Single pass, case-normalised |
| 2 | [`StringLengthManual`](level-2/StringLengthManual.java) | Manual `length()` | Loop until the exception fires |
| 2 | [`StringSplitManual`](level-2/StringSplitManual.java) | Manual `split()` | Count delimiters to size the array |
| 3 | [`CharacterFrequency`](level-3/CharacterFrequency.java) | Frequency of every character | 256-slot ASCII table |
| 3 | [`PalindromeCheck`](level-3/PalindromeCheck.java) | Palindrome test | Two pointers converging inward |

**Worth a second look:**

- **`StringLengthManual`** is the one that makes exceptions click. It calls `charAt(count)` in an infinite loop and lets `IndexOutOfBoundsException` be the *stop condition* — when the catch block fires, `count` is the length. It's deliberately the wrong way to find a string's length, and that's exactly what makes the mechanism visible.
- **`CharacterOccurrences`** solves the fixed-size-array problem by scanning twice: once to count matches so the array can be sized correctly, once to fill it. This is what you do before `ArrayList` is on the syllabus.
- **`CharacterFrequency`** zeroes each slot right after printing it, so a character appearing four times still only prints once.
- **`StringSplitManual`** needs `spaceCount + 1` slots — three spaces produce four words — and the final word is written after the loop ends, since there's no trailing delimiter to trigger it.

```bash
cd level-2
javac StringLengthManual.java
java  StringLengthManual
```
