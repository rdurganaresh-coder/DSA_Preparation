package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0494_Target_Sum {
    public int findTargetSumWays(int[] nums, int target) {
        int s = Arrays.stream(nums).sum();
        if (s < target || (s - target) % 2 != 0) {
            return 0;
        }
        int m = nums.length;
        int n = (s - target) / 2;
        int[][] f = new int[m + 1][n + 1];
        f[0][0] = 1;
        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                f[i][j] = f[i - 1][j];
                if (j >= nums[i - 1]) {
                    f[i][j] += f[i - 1][j - nums[i - 1]];
                }
            }
        }
        return f[m][n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0494_Target_Sum _tcSol = new Solution0494_Target_Sum();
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