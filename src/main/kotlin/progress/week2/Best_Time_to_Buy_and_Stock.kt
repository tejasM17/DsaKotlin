package progress.week2

class Best_Time_to_Buy_and_Stock {
    fun maxProfit(prices: IntArray): Int {
        var buy = Int.MAX_VALUE
        var profit = 0

        for (price in prices) {
            if (price < buy) buy = price
            if (price - buy > profit) profit = price - buy
        }

        return profit
    }
}

fun main() {
    val prices = intArrayOf(7, 1, 5, 3, 6, 4)
    val ans = Best_Time_to_Buy_and_Stock().maxProfit(prices)
    println(ans.toString())
}