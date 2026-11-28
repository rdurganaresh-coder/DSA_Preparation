package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1922_Count_Good_Numbers {
    private final int mod = (int) 1e9 + 7;

    public int countGoodNumbers(long n) {
        return (int) (qpow(5, (n + 1) >> 1) * qpow(4, n >> 1) % mod);
    }

    private long qpow(long x, long n) {
        long res = 1;
        while (n != 0) {
            if ((n & 1) == 1) {
                res = res * x % mod;
            }
            x = x * x % mod;
            n >>= 1;
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1922_Count_Good_Numbers _tcSol = new Solution1922_Count_Good_Numbers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 1");
        try {
            long n = 1L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodNumbers(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4");
        try {
            long n = 4L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodNumbers(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "400");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 50");
        try {
            long n = 50L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodNumbers(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "564908303");
        System.out.println();
    }
}