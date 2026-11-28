package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2708_Maximum_Strength_of_a_Group {
    public long maxStrength(int[] nums) {
        long ans = (long) -1e14;
        int n = nums.length;
        for (int i = 1; i < 1 << n; ++i) {
            long t = 1;
            for (int j = 0; j < n; ++j) {
                if ((i >> j & 1) == 1) {
                    t *= nums[j];
                }
            }
            ans = Math.max(ans, t);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2708_Maximum_Strength_of_a_Group _tcSol = new Solution2708_Maximum_Strength_of_a_Group();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,-1,-5,2,5,-9]");
        try {
            int[] nums = new int[]{3, -1, -5, 2, 5, -9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxStrength(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1350");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-4,-5,-4]");
        try {
            int[] nums = new int[]{-4, -5, -4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxStrength(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();
    }
}