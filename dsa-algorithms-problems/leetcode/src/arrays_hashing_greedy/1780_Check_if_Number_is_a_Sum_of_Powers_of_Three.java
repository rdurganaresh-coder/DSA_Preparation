package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1780_Check_if_Number_is_a_Sum_of_Powers_of_Three {
    public boolean checkPowersOfThree(int n) {
        while (n > 0) {
            if (n % 3 > 1) {
                return false;
            }
            n /= 3;
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1780_Check_if_Number_is_a_Sum_of_Powers_of_Three _tcSol = new Solution1780_Check_if_Number_is_a_Sum_of_Powers_of_Three();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 12");
        try {
            int n = 12;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkPowersOfThree(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 91");
        try {
            int n = 91;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkPowersOfThree(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 21");
        try {
            int n = 21;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkPowersOfThree(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}