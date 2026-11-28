package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1509_Minimum_Difference_Between_Largest_and_Smallest_Value_in_Three_Moves {
    public int minDifference(int[] nums) {
        int n = nums.length;
        if (n < 5) {
            return 0;
        }
        Arrays.sort(nums);
        long ans = 1L << 60;
        for (int l = 0; l <= 3; ++l) {
            int r = 3 - l;
            ans = Math.min(ans, (long) nums[n - 1 - r] - nums[l]);
        }
        return (int) ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1509_Minimum_Difference_Between_Largest_and_Smallest_Value_in_Three_Moves _tcSol = new Solution1509_Minimum_Difference_Between_Largest_and_Smallest_Value_in_Three_Moves();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,3,2,4]");
        try {
            int[] nums = new int[]{5, 3, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDifference(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,5,0,10,14]");
        try {
            int[] nums = new int[]{1, 5, 0, 10, 14};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDifference(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,100,20]");
        try {
            int[] nums = new int[]{3, 100, 20};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDifference(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}