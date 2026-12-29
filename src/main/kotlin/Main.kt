package org.example


fun main() {
    val nums = intArrayOf(0, 1, 0, 3, 12)
    println(nums[1])     // 1  (the second locker)
    println(nums.size)   // 5

    for (i in nums.indices) {
        println("Locker $i has ${nums[i]}")
        if (nums[i] != 0) {
            println("Real item found!")
            val temp = nums[0]    // pour into the spare glass
            nums[0] = nums[1]
            nums[1] = temp
        }
    }
}

