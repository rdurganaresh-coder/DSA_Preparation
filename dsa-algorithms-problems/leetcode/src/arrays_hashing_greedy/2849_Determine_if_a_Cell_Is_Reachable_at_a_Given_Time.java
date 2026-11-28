package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2849_Determine_if_a_Cell_Is_Reachable_at_a_Given_Time {
    public boolean isReachableAtTime(int sx, int sy, int fx, int fy, int t) {
        if (sx == fx && sy == fy) {
            return t != 1;
        }
        int dx = Math.abs(sx - fx);
        int dy = Math.abs(sy - fy);
        return Math.max(dx, dy) <= t;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2849_Determine_if_a_Cell_Is_Reachable_at_a_Given_Time _tcSol = new Solution2849_Determine_if_a_Cell_Is_Reachable_at_a_Given_Time();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "sx = 2, sy = 4, fx = 7, fy = 7, t = 6");
        try {
            int sx = 2;
            int sy = 4;
            int fx = 7;
            int fy = 7;
            int t = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isReachableAtTime(sx, sy, fx, fy, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "sx = 3, sy = 1, fx = 7, fy = 3, t = 3");
        try {
            int sx = 3;
            int sy = 1;
            int fx = 7;
            int fy = 3;
            int t = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isReachableAtTime(sx, sy, fx, fy, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}