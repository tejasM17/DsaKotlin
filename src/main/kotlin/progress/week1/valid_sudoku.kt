package progress.week1

class valid_sudoku {
    fun isValidSudoku(board: Array<CharArray>): Boolean {

//        for (c in 0..8) {
//            val seen = HashSet<Char>()
//            for (r in 0..8){
//                val v = board[r][c]
//                if (v == '.') continue
//                if (!seen.add(v)) return false
//            }
//        }
//
//        for (r in 0..8) {
//            val seen = HashSet<Char>()
//            for (c in 0..8){
//                val v = board[r][c]
//                if (v == '.') continue
//                if (!seen.add(v)) return false
//            }
//        }
        val seen = HashSet<String>()      // one notebook for everything

        for (r in 0..8) {
            for (c in 0..8) {
                val v = board[r][c]
                if (v == '.') continue

                val box = (r / 3) * 3 + c / 3

                if (!seen.add("row $r has $v")) return false
                if (!seen.add("col $c has $v")) return false
                if (!seen.add("box $box has $v")) return false
            }
        }
        return true
    }
}

fun main() {
    val board = arrayOf(charArrayOf('5', '3', '.', '.', '7', '.', '.', '.', '.'), charArrayOf('6', '.', '.', '1', '9', '5', '.', '.', '.'), charArrayOf('.', '9', '8', '.', '.', '.', '.', '6', '.'), charArrayOf('8', '.', '.', '.', '6', '.', '.', '.', '3'), charArrayOf('4', '.', '.', '8', '.', '3', '.', '.', '1'), charArrayOf('7', '.', '.', '.', '2', '.', '.', '.', '6'), charArrayOf('.', '6', '.', '.', '.', '.', '2', '8', '.'), charArrayOf('.', '.', '.', '4', '1', '9', '.', '.', '5'), charArrayOf('.', '.', '.', '.', '8', '.', '.', '7', '9'))
    val ans = valid_sudoku().isValidSudoku(board)
    println(ans.toString())
}