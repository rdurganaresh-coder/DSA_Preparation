package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1523_Count_Odd_Numbers_in_an_Interval_Range {
    public int countOdds(int low, int high) {
        return ((high + 1) >> 1) - (low >> 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1523_Count_Odd_Numbers_in_an_Interval_Range _tcSol = new Solution1523_Count_Odd_Numbers_in_an_Interval_Range();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "low = 3, high = 7");
        try {
            int low = 3;
            int high = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countOdds(low, high)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "low = 8, high = 10");
        try {
            int low = 8;
            int high = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countOdds(low, high)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}