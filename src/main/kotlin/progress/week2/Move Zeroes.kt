package progress.week2

/**
 * 283. Move Zeroes | Easy | https://leetcode.com/problems/move-zeroes/
 * Pattern: Two Pointers (read/write)   Topic: Arrays, Two Pointers
 * Signal:  "move/remove elements in-place" and "keep the same order"
 * Idea:    i scans every element; pos marks where the next non-zero goes.
 *          On a non-zero, swap nums[i] with nums[pos], then pos++.
 * Brute -> Best: copy into a new array O(n) space -> swap in place O(1) space
 * Time: O(n)   Space: O(1)
 * Edge:    all zeros, no zeros, one element
 * Mistake: printed the Unit return value of moveZeroes
 * Follow-up: move all of value k to the end; do it with fewer writes
 * Alone: N   Confidence: 2   Solved: 2026-12-29   Redo: 01-01, 01-05, 01-19
 */

class Move_Zeroes {
    fun moveZeroes(nums: IntArray): Unit {
        var pos = 0

        for (i in nums.indices) {
            if ( nums[i] != 0) {
                val temp = nums[pos]
                nums[pos] = nums[i]
                nums[i] = temp
                pos++
            }
        }
        println(nums.contentToString())
    }
}

fun main() {
    val nums = intArrayOf(0, 1, 0, 3, 12)
    val ans = Move_Zeroes().moveZeroes(nums)

    println(ans.toString())
}