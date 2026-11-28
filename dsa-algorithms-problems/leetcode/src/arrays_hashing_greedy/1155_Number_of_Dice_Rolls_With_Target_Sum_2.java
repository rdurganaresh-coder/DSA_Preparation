package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;


class Solution1155_Number_of_Dice_Rolls_With_Target_Sum_2 {
    public int numRollsToTarget(int n, int k, int target) {
        final int mod = (int) 1e9 + 7;
        int[] f = new int[target + 1];
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            int[] g = new int[target + 1];
            for (int j = 1; j <= Math.min(target, i * k); ++j) {
                for (int h = 1; h <= Math.min(j, k); ++h) {
                    g[j] = (g[j] + f[j - h]) % mod;
                }
            }
            f = g;
        }
        return f[target];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1155_Number_of_Dice_Rolls_With_Target_Sum_2 _tcSol = new Solution1155_Number_of_Dice_Rolls_With_Target_Sum_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 1, k = 6, target = 3");
        try {
            int n = 1;
            int k = 6;
            int target = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRollsToTarget(n, k, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 2, k = 6, target = 7");
        try {
            int n = 2;
            int k = 6;
            int target = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRollsToTarget(n, k, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 30, k = 30, target = 500");
        try {
            int n = 30;
            int k = 30;
            int target = 500;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRollsToTarget(n, k, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "222616187");
        System.out.println();
    }
}