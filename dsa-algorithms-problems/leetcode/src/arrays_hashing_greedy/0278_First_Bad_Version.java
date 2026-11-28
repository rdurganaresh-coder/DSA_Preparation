package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;/* The isBadVersion API is defined in the parent class VersionControl.


      boolean isBadVersion(int version); */


import util.LeetCodeUtils;

// 1. Concrete VersionControl superclass implementing the isBadVersion API
class VersionControl {
    private int badVersion = 4; // Default first bad version

    public void setBadVersion(int badVersion) {
        this.badVersion = badVersion;
    }

    /**
     * @param version the version number to check
     * @return true if version is bad (>= badVersion), false otherwise
     */
    public boolean isBadVersion(int version) {
        return version >= badVersion;
    }
}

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
