package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2919_Minimum_Increment_Operations_to_Make_Array_Beautiful {
    public long minIncrementOperations(int[] nums, int k) {
        long f = 0, g = 0, h = 0;
        for (int x : nums) {
            long hh = Math.min(Math.min(f, g), h) + Math.max(k - x, 0);
            f = g;
            g = h;
            h = hh;
        }
        return Math.min(Math.min(f, g), h);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2919_Minimum_Increment_Operations_to_Make_Array_Beautiful _tcSol = new Solution2919_Minimum_Increment_Operations_to_Make_Array_Beautiful();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,0,0,2], k = 4");
        try {
            int[] nums = new int[]{2, 3, 0, 0, 2};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minIncrementOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,1,3,3], k = 5");
        try {
            int[] nums = new int[]{0, 1, 3, 3};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minIncrementOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,1,2], k = 1");
        try {
            int[] nums = new int[]{1, 1, 2};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minIncrementOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}