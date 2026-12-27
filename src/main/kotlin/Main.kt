package org.example


fun main() {
    val name = "Tejas";
    println(name)

    var age = 20;
    println(age)

    age = 21

    println(age)
    val nums = intArrayOf(5, 15, 25, 35);
    val left = intArrayOf()

    for (i in 0 until nums.size ) {
        left[i] = left[i - 1] * nums[i - 1]
    }
    println(left.contentToString())
}