package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2543_Check_if_Point_Is_Reachable {
    public boolean isReachable(int targetX, int targetY) {
        int x = gcd(targetX, targetY);
        return (x & (x - 1)) == 0;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2543_Check_if_Point_Is_Reachable _tcSol = new Solution2543_Check_if_Point_Is_Reachable();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "targetX = 6, targetY = 9");
        try {
            int targetX = 6;
            int targetY = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isReachable(targetX, targetY)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "targetX = 4, targetY = 7");
        try {
            int targetX = 4;
            int targetY = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isReachable(targetX, targetY)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}