package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3065_Minimum_Operations_to_Exceed_Threshold_Value_I {
    public int minOperations(int[] nums, int k) {
        int ans = 0;
        for (int x : nums) {
            if (x < k) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3065_Minimum_Operations_to_Exceed_Threshold_Value_I _tcSol = new Solution3065_Minimum_Operations_to_Exceed_Threshold_Value_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,11,10,1,3], k = 10");
        try {
            int[] nums = new int[]{2, 11, 10, 1, 3};
            int k = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,2,4,9], k = 1");
        try {
            int[] nums = new int[]{1, 1, 2, 4, 9};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,1,2,4,9], k = 9");
        try {
            int[] nums = new int[]{1, 1, 2, 4, 9};
            int k = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}