package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2124_Check_if_All_A_s_Appears_Before_All_B_s {
    public boolean checkString(String s) {
        return !s.contains("ba");
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2124_Check_if_All_A_s_Appears_Before_All_B_s _tcSol = new Solution2124_Check_if_All_A_s_Appears_Before_All_B_s();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aaabbb\"");
        try {
            String s = "aaabbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abab\"");
        try {
            String s = "abab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"bbb\"");
        try {
            String s = "bbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}