# Problem Note Template

Copy this block to the **top of each `.kt` file**. Fill every line; keep each line short.

## The template

```kotlin
/**
 * <number>. <Problem name> | <Easy/Medium/Hard> | <LeetCode link>
 * Pattern: <one pattern>            Topic: <Arrays, Hashing, ...>
 * Signal:  <the clue in the problem that told me the pattern>
 * Idea:    <2 lines max: how it works>
 * Brute -> Best: <brute force + its cost> -> <best + why it is faster>
 * Time: O(?)   Space: O(?)
 * Edge:    <empty, 1 element, duplicates, negatives, overflow...>
 * Mistake: <what went wrong, or "none">
 * Follow-up: <variation an interviewer may ask>
 * Alone: Y/N   Confidence: 1-5   Solved: <date>   Redo: <+3d>, <+7d>, <+21d>
 */
```

## Filled example

```kotlin
/**
 * 1. Two Sum | Easy | https://leetcode.com/problems/two-sum/
 * Pattern: Hash Map (complement lookup)   Topic: Arrays, Hashing
 * Signal:  "find a pair with target" on an unsorted array
 * Idea:    For each x, check if (target - x) was seen. If yes, answer. Else store x -> index.
 * Brute -> Best: check all pairs O(n^2) -> one pass with a map O(n)
 * Time: O(n)   Space: O(n)
 * Edge:    duplicates (3 + 3 = 6), negatives, no answer
 * Mistake: stored x before checking, so it used the same element twice
 * Follow-up: sorted input? -> two pointers, O(1) space
 * Alone: Y   Confidence: 4   Solved: 2026-12-22   Redo: 12-25, 12-29, 01-12
 */
fun twoSum(nums: IntArray, target: Int): IntArray {
    val seen = HashMap<Int, Int>()
    for ((i, x) in nums.withIndex()) {
        seen[target - x]?.let { return intArrayOf(it, i) }
        seen[x] = i
    }
    return intArrayOf()
}
```

## How to think about any problem (5 steps, in this order)

Say these out loud. Interviewers want to hear them.

1. **Restate + constraints.** What is the input? How big is `n`?
2. **Brute force first.** What is the simplest correct way, and its cost?
3. **Find the slow part.** Which repeated work makes it slow?
4. **Fix it with a pattern or data structure.** (map, two pointers, heap, DP... see `PATTERNS.md`)
5. **Test edge cases, then code.** Empty, one item, duplicates, big values.

### Use `n` to guess the target complexity

| Constraint on n | Target |
|---|---|
| n ≤ 20 | Backtracking, O(2^n) is OK |
| n ≤ 1,000 | O(n²) is OK |
| n ≤ 100,000 | O(n log n) or O(n) |
| n ≥ 1,000,000 | O(n) or O(log n) |

## What to write in each line

| Line | Good example | Bad example |
|---|---|---|
| Signal | "contiguous subarray + condition" | "it was a sliding window" |
| Idea | "Expand right, shrink left while invalid" | (long paragraph) |
| Mistake | "forgot to reset the counter" | "bug" |
| Follow-up | "what if the stream is infinite?" | (empty) |

## Confidence scale

| Score | Meaning |
|---|---|
| 1 | Needed the solution, still don't get it |
| 2 | Needed a hint |
| 3 | Solved alone, slowly or with bugs |
| 4 | Solved alone, clean |
| 5 | Could explain and code it in 10 minutes, cold |

Always count **Alone = Y** only if I did not read the solution before writing the first working version.
