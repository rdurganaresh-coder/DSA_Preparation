package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2518_Number_of_Great_Partitions {
    private static final int MOD = (int) 1e9 + 7;

    public int countPartitions(int[] nums, int k) {
        long s = 0;
        for (int v : nums) {
            s += v;
        }
        if (s < k * 2) {
            return 0;
        }
        int n = nums.length;
        long[][] f = new long[n + 1][k];
        f[0][0] = 1;
        long ans = 1;
        for (int i = 1; i <= n; ++i) {
            int v = nums[i - 1];
            ans = ans * 2 % MOD;
            for (int j = 0; j < k; ++j) {
                f[i][j] = f[i - 1][j];
                if (j >= v) {
                    f[i][j] = (f[i][j] + f[i - 1][j - v]) % MOD;
                }
            }
        }
        for (int j = 0; j < k; ++j) {
            ans = (ans - f[n][j] * 2 % MOD + MOD) % MOD;
        }
        return (int) ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2518_Number_of_Great_Partitions _tcSol = new Solution2518_Number_of_Great_Partitions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,4], k = 4");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,3,3], k = 4");
        try {
            int[] nums = new int[]{3, 3, 3};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [6,6], k = 2");
        try {
            int[] nums = new int[]{6, 6};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}