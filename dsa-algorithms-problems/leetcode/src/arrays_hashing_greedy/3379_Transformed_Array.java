package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3379_Transformed_Array {
    public int[] constructTransformedArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = nums[(i + nums[i] % n + n) % n];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3379_Transformed_Array _tcSol = new Solution3379_Transformed_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,-2,1,1]");
        try {
            int[] nums = new int[]{3, -2, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.constructTransformedArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,1,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-1,4,-1]");
        try {
            int[] nums = new int[]{-1, 4, -1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.constructTransformedArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1,-1,4]");
        System.out.println();
    }
}
