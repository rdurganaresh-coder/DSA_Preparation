/* The isBadVersion API is defined in the parent class VersionControl.
import util.*;

      boolean isBadVersion(int version); */

class Solution0278_First_Bad_Version extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1, r = n;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (isBadVersion(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int firstBadVersion(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0278_First_Bad_Version (unsupported types (int firstBadVersion(...)))");
        try {
            Solution0278_First_Bad_Version _tcSol = new Solution0278_First_Bad_Version();
            Object _res = _tcSol.firstBadVersion(0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
