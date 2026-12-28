package progress.week2

class Valid_Palindrome {
    fun isPalindrome(s: String): Boolean {
        var l = 0
        var r = s.lastIndex

        while (l < r) {
           if (!s[l].isLetterOrDigit()){
               l++
               continue
           }

            if (!s[r].isLetterOrDigit()){
                r--
                continue
            }

            if (s[l].lowercaseChar() != s[r].lowercaseChar()) {
                return false
            }
            l++
            r--
        }
    return true
    }
}


fun main() {
    val s = "a."
    val ans = Valid_Palindrome().isPalindrome(s)
    println(ans.toString())
}