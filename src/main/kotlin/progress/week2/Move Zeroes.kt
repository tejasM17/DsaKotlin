package progress.week2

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