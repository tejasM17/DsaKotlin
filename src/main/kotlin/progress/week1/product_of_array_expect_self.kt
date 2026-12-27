package progress.week1

/**
 * 238. Product of Array Except Self | Medium | https://leetcode.com/problems/product-of-array-except-self/
 * Pattern: Prefix & Suffix            Topic: Arrays
 * Signal:  "every element except itself", no division
 * Idea:    Pass 1 (left to right): store left product. Pass 2 (right to left): multiply by right product.
 *          Always write first, then multiply.
 * Brute -> Best: two loops O(n^2) -> two passes O(n), reuses earlier products
 * Time: O(n)   Space: O(1) extra (answer array not counted)
 * Edge:    one zero, two or more zeros, negatives
 * Mistake: tried to think about all numbers at once instead of building them up
 * Follow-up: why not division? (not allowed, and zeros break it)
 * Alone: N   Confidence: 2   Solved: 2026-12-27   Redo: 12-30, 01-03, 01-17
 */

class product_of_array_expect_self {
    fun productExceptSelf(nums: IntArray): IntArray {
        val n = nums.size
        val ans = IntArray(n)

        var left = 1
        for (i in 0 until n) {
            ans[i] = left
            left *= nums[i]
        }

        var right = 1

        for (i in n - 1 downTo 0) {
            ans[i] *= right
            right *= nums[i]
        }
        return ans
    }
}

fun main() {
    val nums = intArrayOf(-1, 1, 0, -3, 3)
    val ans = product_of_array_expect_self().productExceptSelf(nums)
    println(ans.contentToString())
}