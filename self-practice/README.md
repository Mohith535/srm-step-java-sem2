# Self-Practice

Work done outside the lab syllabus — nothing here was assigned.

## [Patterns](patterns/)

Nested-loop star patterns, the standard way to build intuition for how an inner loop bound relates to the outer loop counter.

| Program | Output | The difference |
|---|---|---|
| [`Pattern1`](patterns/Pattern1.java) | 5×5 square of stars | Inner loop runs to a **constant** — `j <= cols` |
| [`Pattern2`](patterns/Pattern2.java) | Right-angled triangle | Inner loop runs to the **outer counter** — `j <= i` |

```
Pattern1          Pattern2
* * * * *         *
* * * * *         * *
* * * * *         * * *
* * * * *         * * * *
* * * * *         * * * * *
```

One character of difference between the two programs — `cols` becomes `i` — and the shape changes completely. That's the whole lesson: the inner loop's bound is what controls the shape, and tying it to the outer counter is how every triangular pattern works.

```bash
cd patterns && javac Pattern2.java && java Pattern2
```
