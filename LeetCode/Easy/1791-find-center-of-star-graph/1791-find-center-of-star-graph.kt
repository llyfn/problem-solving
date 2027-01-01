class Solution {
    fun findCenter(edges: Array<IntArray>) = edges[0].intersect(edges[1].toSet()).first()
}