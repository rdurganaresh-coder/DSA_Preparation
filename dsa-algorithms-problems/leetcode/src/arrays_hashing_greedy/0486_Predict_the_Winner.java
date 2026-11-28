package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0486_Predict_the_Winner {
    private int[] nums;
    private int[][] f;

    public boolean predictTheWinner(int[] nums) {
        this.nums = nums;
        int n = nums.length;
        f = new int[n][n];
        return dfs(0, n - 1) >= 0;
    }

    private int dfs(int i, int j) {
        if (i > j) {
            return 0;
        }
        if (f[i][j] != 0) {
            return f[i][j];
        }
        return f[i][j] = Math.max(nums[i] - dfs(i + 1, j), nums[j] - dfs(i, j - 1));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0486_Predict_the_Winner _tcSol = new Solution0486_Predict_the_Winner();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,5,2]");
        try {
            int[] nums = new int[]{1, 5, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.predictTheWinner(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,5,233,7]");
        try {
            int[] nums = new int[]{1, 5, 233, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.predictTheWinner(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}