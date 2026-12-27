package org.example


fun firstRepeat(arr: IntArray): Int {
    val set = HashSet<Int>()
    if (arr.isEmpty()) return  -1
    var repeate = 0
    for (i in arr) {
        if (!set.add(i)){
            repeate = i
            return -1
        }

    }
    return repeate
}

fun main() {
    val arr = intArrayOf(5, 5, 2, 8, 2, 5, 2)
    val ans = firstRepeat(arr)
    println(ans)
}

