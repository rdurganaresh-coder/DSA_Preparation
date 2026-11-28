package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1877_Minimize_Maximum_Pair_Sum_in_Array {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int ans = 0, n = nums.length;
        for (int i = 0; i < n >> 1; ++i) {
            ans = Math.max(ans, nums[i] + nums[n - i - 1]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1877_Minimize_Maximum_Pair_Sum_in_Array _tcSol = new Solution1877_Minimize_Maximum_Pair_Sum_in_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,5,2,3]");
        try {
            int[] nums = new int[]{3, 5, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minPairSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,5,4,2,4,6]");
        try {
            int[] nums = new int[]{3, 5, 4, 2, 4, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minPairSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();
    }
}