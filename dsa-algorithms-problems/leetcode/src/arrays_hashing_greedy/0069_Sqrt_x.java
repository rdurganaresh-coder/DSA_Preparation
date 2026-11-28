package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0069_Sqrt_x {
    public int mySqrt(int x) {
        int l = 0, r = x;
        while (l < r) {
            int mid = (l + r + 1) >>> 1;
            if (mid > x / mid) {
                r = mid - 1;
            } else {
                l = mid;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0069_Sqrt_x _tcSol = new Solution0069_Sqrt_x();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "x = 4");
        try {
            int x = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mySqrt(x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "x = 8");
        try {
            int x = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mySqrt(x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}