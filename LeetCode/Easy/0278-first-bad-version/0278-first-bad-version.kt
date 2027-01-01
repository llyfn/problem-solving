/* The isBadVersion API is defined in the parent class VersionControl.
      fun isBadVersion(version: Int) : Boolean {} */

class Solution: VersionControl() {
    override fun firstBadVersion(n: Int) : Int {
        var (min, max) = 1 to n
        while (min < max) {
            val mid = min + (max - min) / 2
            if (isBadVersion(mid)) max = mid else min = mid + 1
        }
        return min
    }
}