# Console Projects

Three applications built the same way: a numbered list of use cases (`UC1`, `UC2`, …), each one adding a single capability on top of the last, committed as it was completed.

---

## 🎮 [Tic-Tac-Toe](tic-tac-toe/)

A console Tic-Tac-Toe, and the largest program of the semester. Built across five use cases:

| UC | Capability |
|:---:|---|
| 1 | Create a 3×3 `char[][]` filled with `-`, and render it |
| 2 | Randomised toss (`Random.nextInt(2)`) decides who starts and who gets `X` |
| 3 | Read the player's chosen slot, numbered 1–9 |
| 4 | Map that slot onto grid coordinates |
| 5 | Validate the move — in bounds, and the cell is empty |

**The interesting part is UC4.** A user thinks in slots 1–9; the array thinks in `[row][col]`. The conversion is two lines of integer arithmetic:

```java
int row = (slot - 1) / 3;   // integer division gives the row
int col = (slot - 1) % 3;   // remainder gives the column
```

Subtracting 1 first shifts the user's 1-based numbering to the array's 0-based numbering — without it, slot 3 lands on row 1 instead of row 0.

Game state (`playerSymbol`, `computerSymbol`, `currentPlayer`) is held as static fields so every use-case method can reach it, and validation reports *why* a move failed — out of bounds or already occupied — rather than a single generic rejection.

```bash
cd tic-tac-toe && javac TicTacToe.java && java TicTacToe
```

---

## 🎨 [OOPS Banner](oops-banner/)

Prints the word `OOPS` as seven-row ASCII art:

```
 *****     *****     *****     *****
*     *   *     *   *     *   *
*     *   *     *   *     *   *
*     *   *     *    *****     *****
*     *   *     *   *               *
*     *   *     *   *               *
 *****     *****    *          *****
```

Every letter is a `String[]` of seven rows, stored in a `HashMap<Character, String[]>`. The renderer walks **row-by-row across all characters** — printing row 0 of every letter, then row 1, and so on — accumulating each line with a `StringBuilder`.

The point of the design is the separation: `buildPatternMap()` holds the data, `renderBanner()` holds the logic. Supporting a new letter means adding one map entry. The rendering code never changes, and it will print any word whose letters are in the map.

```bash
cd oops-banner && javac OOPSBannerApp.java && java OOPSBannerApp
```

---

## 👋 [HelloApp](hello-app/)

Where the course began. It takes the `String[] args` parameter that every `main` method has and actually uses it:

- No arguments → `Hello, World!`
- Any number of names → greets them all, joined with `String.join(", ", args)`

```bash
cd hello-app && javac HelloApp.java

java HelloApp                    # → Hello, World!
java HelloApp Mohith             # → Hello, Mohith!
java HelloApp Mohith Ananya Ravi # → Hello, Mohith, Ananya, Ravi!
```

Small, but it's the first program in the semester whose behaviour changes based on how it's invoked — and the one that introduced the Git and GitHub workflow used for everything after it.
