package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3405_Count_the_Number_of_Arrays_with_K_Matching_Adjacent_Elements {
    private static final int N = (int) 1e5 + 10;
    private static final int MOD = (int) 1e9 + 7;
    private static final long[] f = new long[N];
    private static final long[] g = new long[N];

    static {
        f[0] = 1;
        g[0] = 1;
        for (int i = 1; i < N; ++i) {
            f[i] = f[i - 1] * i % MOD;
            g[i] = qpow(f[i], MOD - 2);
        }
    }

    public static long qpow(long a, int k) {
        long res = 1;
        while (k != 0) {
            if ((k & 1) == 1) {
                res = res * a % MOD;
            }
            k >>= 1;
            a = a * a % MOD;
        }
        return res;
    }

    public static long comb(int m, int n) {
        return (int) f[m] * g[n] % MOD * g[m - n] % MOD;
    }

    public int countGoodArrays(int n, int m, int k) {
        return (int) (comb(n - 1, k) * m % MOD * qpow(m - 1, n - k - 1) % MOD);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3405_Count_the_Number_of_Arrays_with_K_Matching_Adjacent_Elements _tcSol = new Solution3405_Count_the_Number_of_Arrays_with_K_Matching_Adjacent_Elements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3, m = 2, k = 1");
        try {
            int n = 3;
            int m = 2;
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodArrays(n, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4, m = 2, k = 2");
        try {
            int n = 4;
            int m = 2;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodArrays(n, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 5, m = 2, k = 0");
        try {
            int n = 5;
            int m = 2;
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodArrays(n, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}