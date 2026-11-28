package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1752_Check_if_Array_Is_Sorted_and_Rotated {
    public boolean check(int[] nums) {
        int cnt = 0;
        for (int i = 0, n = nums.length; i < n; ++i) {
            if (nums[i] > nums[(i + 1) % n]) {
                ++cnt;
            }
        }
        return cnt <= 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1752_Check_if_Array_Is_Sorted_and_Rotated _tcSol = new Solution1752_Check_if_Array_Is_Sorted_and_Rotated();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,4,5,1,2]");
        try {
            int[] nums = new int[]{3, 4, 5, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.check(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,1,3,4]");
        try {
            int[] nums = new int[]{2, 1, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.check(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3]");
        try {
            int[] nums = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.check(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}