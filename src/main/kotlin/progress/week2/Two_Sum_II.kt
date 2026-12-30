package progress.week2

/**
 * 167. Two Sum II - Input Array Is Sorted | Medium | https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * Pattern: Two Pointers                Topic: Arrays
 * Signal:  Sorted array + find a pair that adds to target
 * Idea:    Put l at the start and r at the end. Sum too small -> l++, too big -> r--, equal -> return.
 * Brute -> Best: Try every pair O(n^2) -> two pointers O(n), each move discards numbers that can't work
 * Time: O(n)   Space: O(1)
 * Edge:    Negatives (-1 + 0), duplicates (3 + 3), only 2 elements, answer at both ends
 * Mistake: Moved pointers twice per round; used indexOf on a position instead of using l and r directly
 * Follow-up: Array not sorted? -> HashMap (Two Sum I), O(n) time, O(n) space. Return all pairs? -> skip duplicates
 * Alone: N   Confidence: 2   Solved: 2026-12-30   Redo: 2027-01-02, 2027-01-06, 2027-01-20
 */

class Two_Sum_II {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var l = 0
        var r = numbers.size - 1

        while (l < r) {
            val sum = numbers[l] + numbers[r]

            when{
                sum > target -> r--
                sum < target -> l--
                else -> return intArrayOf(++l, ++r)
            }
        }
        return intArrayOf()
    }
}

fun main() {
    val numbers = intArrayOf(2,7,11,15)
    val target = 9

    val ans = Two_Sum_II().twoSum(numbers, target)
    println(ans.contentToString())
}