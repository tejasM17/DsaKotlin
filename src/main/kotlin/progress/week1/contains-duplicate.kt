package progress.week1


fun containsDuplicate(nums: IntArray): Boolean {
    val sortNum = nums.toSet().sorted()

    val tolst = nums.union(setOf(5,4,712,2,5,3,9))
    println("$sortNum \n tolst = $tolst ")

    return nums.size != sortNum.size
}


fun main() {
    val nums = intArrayOf(1, 2, 3, 4)
    println(containsDuplicate(nums).toString())

}