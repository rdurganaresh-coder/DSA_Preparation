package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1470_Shuffle_the_Array {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[n << 1];
        for (int i = 0, j = 0; i < n; ++i) {
            ans[j++] = nums[i];
            ans[j++] = nums[i + n];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1470_Shuffle_the_Array _tcSol = new Solution1470_Shuffle_the_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,5,1,3,4,7], n = 3");
        try {
            int[] nums = new int[]{2, 5, 1, 3, 4, 7};
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shuffle(nums, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3,5,4,1,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4,4,3,2,1], n = 4");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 4, 3, 2, 1};
            int n = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shuffle(nums, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,4,2,3,3,2,4,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,1,2,2], n = 2");
        try {
            int[] nums = new int[]{1, 1, 2, 2};
            int n = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shuffle(nums, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,1,2]");
        System.out.println();
    }
}