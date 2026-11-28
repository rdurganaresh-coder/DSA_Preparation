package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1991_Find_the_Middle_Index_in_Array {
    public int findMiddleIndex(int[] nums) {
        int l = 0, r = Arrays.stream(nums).sum();
        for (int i = 0; i < nums.length; ++i) {
            r -= nums[i];
            if (l == r) {
                return i;
            }
            l += nums[i];
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1991_Find_the_Middle_Index_in_Array _tcSol = new Solution1991_Find_the_Middle_Index_in_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,-1,8,4]");
        try {
            int[] nums = new int[]{2, 3, -1, 8, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMiddleIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,-1,4]");
        try {
            int[] nums = new int[]{1, -1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMiddleIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2,5]");
        try {
            int[] nums = new int[]{2, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMiddleIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
