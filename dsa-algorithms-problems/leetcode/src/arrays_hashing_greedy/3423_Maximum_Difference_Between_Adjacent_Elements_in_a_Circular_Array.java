package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3423_Maximum_Difference_Between_Adjacent_Elements_in_a_Circular_Array {
    public int maxAdjacentDistance(int[] nums) {
        int n = nums.length;
        int ans = Math.abs(nums[0] - nums[n - 1]);
        for (int i = 1; i < n; ++i) {
            ans = Math.max(ans, Math.abs(nums[i] - nums[i - 1]));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3423_Maximum_Difference_Between_Adjacent_Elements_in_a_Circular_Array _tcSol = new Solution3423_Maximum_Difference_Between_Adjacent_Elements_in_a_Circular_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,4]");
        try {
            int[] nums = new int[]{1, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxAdjacentDistance(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-5,-10,-5]");
        try {
            int[] nums = new int[]{-5, -10, -5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxAdjacentDistance(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}
