package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution2811_Check_if_it_is_Possible_to_Split_Array {
    private Boolean[][] f;
    private int[] s;
    private int m;

    public boolean canSplitArray(List<Integer> nums, int m) {
        int n = nums.size();
        f = new Boolean[n][n];
        s = new int[n + 1];
        for (int i = 1; i <= n; ++i) {
            s[i] = s[i - 1] + nums.get(i - 1);
        }
        this.m = m;
        return dfs(0, n - 1);
    }

    private boolean dfs(int i, int j) {
        if (i == j) {
            return true;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        for (int k = i; k < j; ++k) {
            boolean a = k == i || s[k + 1] - s[i] >= m;
            boolean b = k == j - 1 || s[j + 1] - s[k + 1] >= m;
            if (a && b && dfs(i, k) && dfs(k + 1, j)) {
                return f[i][j] = true;
            }
        }
        return f[i][j] = false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2811_Check_if_it_is_Possible_to_Split_Array _tcSol = new Solution2811_Check_if_it_is_Possible_to_Split_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2, 2, 1], m = 4");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 2, 1);
            int m = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canSplitArray(nums, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2, 1, 3], m = 5");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 1, 3);
            int m = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canSplitArray(nums, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2, 3, 3, 2, 3], m = 6");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 3, 3, 2, 3);
            int m = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canSplitArray(nums, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}