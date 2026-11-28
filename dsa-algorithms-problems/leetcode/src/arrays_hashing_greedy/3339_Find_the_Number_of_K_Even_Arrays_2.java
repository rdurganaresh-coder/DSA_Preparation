package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3339_Find_the_Number_of_K_Even_Arrays_2 {
    public int countOfArrays(int n, int m, int k) {
        int[][][] f = new int[n + 1][k + 1][2];
        int cnt0 = m / 2;
        int cnt1 = m - cnt0;
        final int mod = (int) 1e9 + 7;
        f[0][0][1] = 1;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j <= k; ++j) {
                f[i][j][0]
                    = (int) (1L * cnt0 * (f[i - 1][j][1] + (j > 0 ? f[i - 1][j - 1][0] : 0)) % mod);
                f[i][j][1] = (int) (1L * cnt1 * (f[i - 1][j][0] + f[i - 1][j][1]) % mod);
            }
        }
        return (f[n][k][0] + f[n][k][1]) % mod;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3339_Find_the_Number_of_K_Even_Arrays_2 _tcSol = new Solution3339_Find_the_Number_of_K_Even_Arrays_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3, m = 4, k = 2");
        try {
            int n = 3;
            int m = 4;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countOfArrays(n, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 5, m = 1, k = 0");
        try {
            int n = 5;
            int m = 1;
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countOfArrays(n, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 7, m = 7, k = 5");
        try {
            int n = 7;
            int m = 7;
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countOfArrays(n, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5832");
        System.out.println();
    }
}
