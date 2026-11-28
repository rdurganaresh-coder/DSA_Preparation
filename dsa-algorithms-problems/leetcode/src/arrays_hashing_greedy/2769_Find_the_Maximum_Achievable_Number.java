package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2769_Find_the_Maximum_Achievable_Number {
    public int theMaximumAchievableX(int num, int t) {
        return num + t * 2;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2769_Find_the_Maximum_Achievable_Number _tcSol = new Solution2769_Find_the_Maximum_Achievable_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 4, t = 1");
        try {
            int num = 4;
            int t = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.theMaximumAchievableX(num, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 3, t = 2");
        try {
            int num = 3;
            int t = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.theMaximumAchievableX(num, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}