package progress.week2

class `3_sum` {
    fun threeSum(nums: IntArray): List<List<Int>> {
        val result = mutableListOf<List<Int>>()
        nums.sort()
        for (i in 0 until nums.size - 2) {
            if (i > 0 && nums[i] == nums[i - 1]) continue
            var l = i + 1
            var r = nums.size - 1

            while (l < r) {
                val sum = nums[l] + nums[r] + nums[i]
                when {
                    sum < 0 -> l++
                    sum > 0 -> r--
                    sum == 0 -> {
                        result.add(listOf(nums[i], nums[l], nums[r]))
                        r--
                        l++
                        while (l < r && nums[l] == nums[l - 1]) l++
                        while (l < r && nums[r] == nums[r + 1]) r--
                    }
                }
            }
        }
        return result
    }
}


fun main() {
    val nums = intArrayOf(0,1,1)
    val ans = `3_sum`().threeSum(nums)
    println(ans.toString())
}