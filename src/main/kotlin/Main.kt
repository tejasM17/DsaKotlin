package org.example


fun main() {
    val nums = intArrayOf(3, 1, 2)
    val res = mutableListOf<List<Int>>()
    var l = 0
    var r = nums.size -1
    while (l < r) {
        println("l = $l, r = $r")
        l++
        r--
    }
}

