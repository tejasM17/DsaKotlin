package progress.week1

class valid_anargam {
    fun isAnagram(s: String, t: String): Boolean {
        val ht = HashMap<Char, Int>()
        val ht2 = HashMap<Char, Int>()

        if (s.length != t.length) return false

        for (i in s) {
            ht[i] = (ht[i] ?: 0) + 1
        }
        for (i in  t) {
            ht2[i] = (ht2[i] ?: 0) + 1
        }
        if (ht == ht2) {
            return true
        }
        else return false
    }
}

fun main() {
    val s = "rat"
    val t = "car"

    val res = valid_anargam()
    println(res.isAnagram(s, t).toString())
}