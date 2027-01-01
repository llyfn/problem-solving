class Solution {
    fun maxProfit(n: Int, edges: Array<IntArray>, score: IntArray): Int {
        val pre = IntArray(n)
        edges.forEach { pre[it[1]] = pre[it[1]] or (1 shl it[0]) }
        val dp = IntArray(1 shl n) { -1 }
        dp[0] = 0
        for (i in 0..<(1 shl n)) if (dp[i] >= 0) {
            val mul = i.countOneBits() + 1
            for (j in 0..<n) if ((i shr j) and 1 == 0 && pre[j] and i == pre[j])
                dp[i or (1 shl j)] = maxOf(dp[i or (1 shl j)], dp[i] + mul * score[j])
        }
        return dp[(1 shl n) - 1]
    }
}