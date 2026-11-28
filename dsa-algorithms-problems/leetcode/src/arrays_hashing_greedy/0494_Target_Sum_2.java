package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0494_Target_Sum_2 {
    public int findTargetSumWays(int[] nums, int target) {
        int s = Arrays.stream(nums).sum();
        if (s < target || (s - target) % 2 != 0) {
            return 0;
        }
        int n = (s - target) / 2;
        int[] f = new int[n + 1];
        f[0] = 1;
        for (int num : nums) {
            for (int j = n; j >= num; --j) {
                f[j] += f[j - num];
            }
        }
        return f[n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0494_Target_Sum_2 _tcSol = new Solution0494_Target_Sum_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,1,1,1,1], target = 3");
        try {
            int[] nums = new int[]{1, 1, 1, 1, 1};
            int target = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTargetSumWays(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1], target = 1");
        try {
            int[] nums = new int[]{1};
            int target = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTargetSumWays(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}