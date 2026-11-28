package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0878_Nth_Magical_Number {
    private static final int MOD = (int) 1e9 + 7;

    public int nthMagicalNumber(int n, int a, int b) {
        int c = a * b / gcd(a, b);
        long l = 0, r = (long) (a + b) * n;
        while (l < r) {
            long mid = l + r >>> 1;
            if (mid / a + mid / b - mid / c >= n) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return (int) (l % MOD);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0878_Nth_Magical_Number _tcSol = new Solution0878_Nth_Magical_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 1, a = 2, b = 3");
        try {
            int n = 1;
            int a = 2;
            int b = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nthMagicalNumber(n, a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4, a = 2, b = 3");
        try {
            int n = 4;
            int a = 2;
            int b = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nthMagicalNumber(n, a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}