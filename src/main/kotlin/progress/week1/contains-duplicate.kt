package progress.week1


fun containsDuplicate(nums: IntArray): Boolean {
    val hasset = hashSetOf<Int>()
    println(hasset.toString())

    for (num in nums) {
        if (!hasset.add(num)) return true
    }
    return false
}


fun main() {
    val nums = intArrayOf(1, 2, 3, 4)
    println(containsDuplicate(nums).toString())

}