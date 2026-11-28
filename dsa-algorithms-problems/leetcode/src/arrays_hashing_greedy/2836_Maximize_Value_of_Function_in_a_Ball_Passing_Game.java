package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution2836_Maximize_Value_of_Function_in_a_Ball_Passing_Game {
    public long getMaxFunctionValue(List<Integer> receiver, long k) {
        int n = receiver.size(), m = 64 - Long.numberOfLeadingZeros(k);
        int[][] f = new int[n][m];
        long[][] g = new long[n][m];
        for (int i = 0; i < n; ++i) {
            f[i][0] = receiver.get(i);
            g[i][0] = i;
        }
        for (int j = 1; j < m; ++j) {
            for (int i = 0; i < n; ++i) {
                f[i][j] = f[f[i][j - 1]][j - 1];
                g[i][j] = g[i][j - 1] + g[f[i][j - 1]][j - 1];
            }
        }
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            int p = i;
            long t = 0;
            for (int j = 0; j < m; ++j) {
                if ((k >> j & 1) == 1) {
                    t += g[p][j];
                    p = f[p][j];
                }
            }
            ans = Math.max(ans, p + t);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2836_Maximize_Value_of_Function_in_a_Ball_Passing_Game _tcSol = new Solution2836_Maximize_Value_of_Function_in_a_Ball_Passing_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "receiver = [2,0,1], k = 4");
        try {
            List<Integer> receiver = LeetCodeUtils.list(2, 0, 1);
            long k = 4L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaxFunctionValue(receiver, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "receiver = [1,1,1,2,3], k = 3");
        try {
            List<Integer> receiver = LeetCodeUtils.list(1, 1, 1, 2, 3);
            long k = 3L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaxFunctionValue(receiver, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}