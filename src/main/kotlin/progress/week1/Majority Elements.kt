package progress.week1

class `Majority Elements` {
    fun majorityElement(nums: IntArray): Int {

        var counter = 0
        var curr = nums[0]

        for (i in nums) {
            if (counter <= 0) curr = i

            if (i == curr){
                counter++
            } else {
                counter--
            }
        }
        return curr
    }
}


fun main() {
    val nums = intArrayOf(3, 2, 3)
    val res = `Majority Elements`().majorityElement(nums)

    println(res.toString())
}
