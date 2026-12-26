package progress.week1

class `Top K Frequent Elements` {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val map = HashMap<Int, Int>()

        for (i in  nums) {
            map[i] = (map[i] ?: 0) + 1
        }
        val lst = map.keys.sortedByDescending { map[it] }.take(k).toIntArray()
        println(map)
        return lst
    }

}

fun main() {
    val nums = intArrayOf(1, 1, 1, 2, 2, 3)
    val k = 2

    val ans = `Top K Frequent Elements`().topKFrequent(nums, k)
    println(ans.contentToString())
}