# Patterns Cheat Sheet — "When I see X, think Y"

**Created:** December 22, 2026

Use this while solving (step 4 of the 5-step thinking in `TEMPLATE.md`), and read it before every mock interview. Add my own clues as I learn them.

## Clue → pattern

| Clue in the problem | Pattern | Kotlin tool |
|---|---|---|
| Find a pair / count pairs, unsorted | Hash map (complement) | `HashMap`, `HashSet` |
| Sorted array, pair or triplet | Two pointers | indexes `l`, `r` |
| Contiguous subarray / substring with a condition | Sliding window | `l`, `r`, map of counts |
| Subarray sum equals K (negatives allowed) | Prefix sum + hash map | `HashMap<Int, Int>` |
| "Next greater / smaller element" | Monotonic stack | `ArrayDeque` |
| Matching brackets, undo, nested structure | Stack | `ArrayDeque` |
| Top K, K-th largest/smallest, most frequent | Heap | `PriorityQueue` |
| Median of a stream | Two heaps | max-heap + min-heap |
| Sorted input, or "minimum/maximum value that works" | Binary search (on index or on answer) | `l + (r - l) / 2` |
| Linked list middle, cycle, k-th from end | Fast and slow pointers | two nodes |
| Reverse / reorder a list | In-place pointer changes | dummy node |
| Tree: depth, path, subtree property | DFS (recursion) | recursive function |
| Tree: level by level, shortest steps | BFS | `ArrayDeque` queue |
| BST: order, validity, k-th | In-order traversal | recursion |
| Shortest path, unweighted graph or grid | BFS | queue + visited |
| Connected components, flood fill, islands | DFS / BFS / Union-Find | visited array |
| Dependencies, ordering, "can finish all?" | Topological sort | in-degree + queue |
| Shortest path with weights | Dijkstra | `PriorityQueue` |
| Merge groups, "are they connected?" | Union-Find | parent array |
| All combinations / permutations / subsets | Backtracking | choose, explore, undo |
| Count ways, min/max cost, overlapping subproblems | Dynamic programming | `IntArray` / 2-D array |
| Two strings compared (LCS, edit distance) | 2-D DP | `Array(n) { IntArray(m) }` |
| Intervals: merge, overlap, schedule | Sort by start, then sweep | `sortedBy { it[0] }` |
| Prefix of words, autocomplete | Trie | node with children |
| Locally best choice always works (prove it) | Greedy | sort first |
| Single number, parity, powers of two | Bit manipulation | `xor`, `and`, `shl` |
| Need O(1) get/put with order (LRU) | Hash map + doubly linked list | custom nodes |

## Quick pattern templates (write the skeleton from memory)

```kotlin
// Sliding window (variable)
var l = 0
for (r in s.indices) {
    // add s[r] to window
    while (/* window invalid */) { /* remove s[l] */ l++ }
    // update answer with r - l + 1
}
```

```kotlin
// Binary search on answer
var l = lo; var r = hi
while (l < r) {
    val mid = l + (r - l) / 2
    if (works(mid)) r = mid else l = mid + 1
}
// l is the smallest value that works
```

```kotlin
// BFS on a grid
val q = ArrayDeque<IntArray>()
q.add(intArrayOf(sr, sc)); visited[sr][sc] = true
while (q.isNotEmpty()) {
    val (r, c) = q.removeFirst()
    for ((dr, dc) in listOf(0 to 1, 1 to 0, 0 to -1, -1 to 0)) {
        val nr = r + dr; val nc = c + dc
        if (nr in grid.indices && nc in grid[0].indices && !visited[nr][nc]) {
            visited[nr][nc] = true; q.add(intArrayOf(nr, nc))
        }
    }
}
```

```kotlin
// Backtracking
fun dfs(start: Int, path: MutableList<Int>) {
    result.add(path.toList())          // copy!
    for (i in start until nums.size) {
        path.add(nums[i])              // choose
        dfs(i + 1, path)               // explore
        path.removeAt(path.lastIndex)  // undo
    }
}
```

## Common complexities to say out loud

| Operation | Cost |
|---|---|
| HashMap get/put (average) | O(1) |
| Sort | O(n log n) |
| Heap push/pop | O(log n) |
| Binary search | O(log n) |
| BFS/DFS on a graph | O(V + E) |
| Backtracking subsets | O(2ⁿ) |
| Backtracking permutations | O(n!) |
| Recursion stack depth | counts as space (O(h) for trees) |

## My own clues (add as I learn)

- 
-

## My solved patterns

| Pattern | Problems solved (names) | Clue that told me | Template idea in 1 line |
|---|---|---|---|
| Hash map (canonical key) | Group Anagrams |  | Sort each word’s characters to form a shared key, then append the word to that key’s list. |
