class Solution {
    fun kthDistinct(arr: Array<String>, k: Int): String {
        val cnt = arr.groupingBy { it }.eachCount()
        return arr.filter { cnt[it] == 1 }.getOrElse(k - 1) { "" }
    }
}