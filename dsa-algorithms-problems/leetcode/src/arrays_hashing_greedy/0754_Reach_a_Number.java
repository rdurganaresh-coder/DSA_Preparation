package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0754_Reach_a_Number {
    public int reachNumber(int target) {
        target = Math.abs(target);
        int s = 0, k = 0;
        while (true) {
            if (s >= target && (s - target) % 2 == 0) {
                return k;
            }
            ++k;
            s += k;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0754_Reach_a_Number _tcSol = new Solution0754_Reach_a_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "target = 2");
        try {
            int target = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reachNumber(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "target = 3");
        try {
            int target = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reachNumber(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}