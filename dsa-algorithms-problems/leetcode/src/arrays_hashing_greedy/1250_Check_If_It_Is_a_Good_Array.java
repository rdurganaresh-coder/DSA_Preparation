package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1250_Check_If_It_Is_a_Good_Array {
    public boolean isGoodArray(int[] nums) {
        int g = 0;
        for (int x : nums) {
            g = gcd(x, g);
        }
        return g == 1;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1250_Check_If_It_Is_a_Good_Array _tcSol = new Solution1250_Check_If_It_Is_a_Good_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [12,5,7,23]");
        try {
            int[] nums = new int[]{12, 5, 7, 23};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isGoodArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [29,6,10]");
        try {
            int[] nums = new int[]{29, 6, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isGoodArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,6]");
        try {
            int[] nums = new int[]{3, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isGoodArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}