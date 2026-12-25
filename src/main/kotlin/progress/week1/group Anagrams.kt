package progress.week1

class `group Anagrams` {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
//      Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
        val map = HashMap<String, MutableList<String>>()

        for (word in strs){
            val chars = word.toCharArray()
            chars.sort()
            println(chars)
            val sorted = chars.concatToString()
            map.getOrPut(sorted) {mutableListOf()}.add(word)
        }
        return map.values.toList()
    }
}



fun main() {
    val strs = arrayOf("eat", "tea", "tan", "ate", "nat", "bat")
    val ans = `group Anagrams`().groupAnagrams(strs)
    println(ans.toString())
}