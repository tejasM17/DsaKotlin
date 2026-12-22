# Mistakes Log + Kotlin Gotchas

**Created:** December 22, 2026

Read this file for 5 minutes **before every mock interview or contest**. A mistake I write down once is much less likely to repeat.

## 1. Checklist before submitting

```
[ ] Empty input / single element?
[ ] Duplicates?
[ ] Negative numbers / zero?
[ ] Integer overflow? (use Long)
[ ] Off-by-one in loop bounds and slices?
[ ] Did I update visited BEFORE adding to the queue?
[ ] Did I copy the list before storing it (path.toList())?
[ ] Is the base case of the recursion right?
[ ] Did I say time AND space complexity?
```

## 2. Kotlin gotchas

| Gotcha | Fix |
|---|---|
| `(l + r) / 2` can overflow | `l + (r - l) / 2` |
| Sum or product may exceed Int | Use `Long`: `0L`, `x.toLong()` |
| Max-heap | `PriorityQueue<Int>(compareByDescending { it })` |
| `PriorityQueue` of pairs by 2nd value | `PriorityQueue<IntArray>(compareBy { it[1] })` |
| `s[i]` is a `Char`, not an `Int` | digit: `s[i] - '0'` |
| `substring(a, b)` excludes `b` | check end index |
| Adding the same mutable list to results | add `path.toList()` |
| `listOf(...)` is read-only | use `mutableListOf()` / `ArrayList` |
| `IntArray(n)` starts with zeros | use `Int.MAX_VALUE` / `-1` for "unset" when needed |
| Modifying a list while looping over it | loop over a copy, or use indexes |
| `a == b` on arrays compares references | `a.contentEquals(b)` |
| Using `Int.MIN_VALUE` then subtracting 1 | overflows; use `Long` |
| Recursion too deep on huge input | switch to an iterative stack/queue |

## 3. My repeated mistakes (add a row whenever I make one)

Group them. If a type shows up 3 times, make it a rule.

| Date | Problem | Mistake | Type | Rule to remember |
|---|---|---|---|---|
| 2026-12-22 | Two Sum | Stored x before checking → used the same element twice | Order of operations | Check first, then insert |
| | | | | |

### Mistake types (pick one for the "Type" column)

`Off-by-one` · `Edge case` · `Overflow` · `Wrong pattern` · `Order of operations` · `Forgot visited` · `Wrong base case` · `Mutation bug` · `Complexity too high` · `Misread problem`

## 4. Count by type (update on Sundays)

| Type | Count | Rule |
|---|---|---|
| Off-by-one | 0 | |
| Edge case | 0 | |
| Wrong pattern | 0 | |
| Misread problem | 0 | |
