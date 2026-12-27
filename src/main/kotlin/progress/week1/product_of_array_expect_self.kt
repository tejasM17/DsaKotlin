package progress.week1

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