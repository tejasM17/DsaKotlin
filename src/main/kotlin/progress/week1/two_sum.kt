package progress.week1

//You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
//
//You may assume that each input would have exactly one solution, and you may not use the same element twice.
//
//You can return the answer in any or

class two_sum {
    fun twoSum(nums: IntArray, target: Int): IntArray {
//       comp = num - target
        val visited = HashMap<Int, Int>()

        for (i in nums.indices) {
            var comp = target - nums[i]
            if (visited.containsKey(comp)) {
                return intArrayOf(i, visited[comp]!!)
            }
            visited[nums[i]] = i
        }
        return intArrayOf()
    }
}

fun main() {
    val nums = intArrayOf(2, 7, 11, 15)
    val target = 9
    val res = two_sum()
    val result = res.twoSum(nums, target)
    println("Indices: ${result.contentToString()}")
}