package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1416_Restore_The_Array {
    public int numberOfArrays(String s, int k) {
        final int mod = 1_000_000_007;
        int n = s.length();
        int[] f = new int[n + 1];
        f[n] = 1;
        for (int i = n - 1; i >= 0; --i) {
            if (s.charAt(i) == '0') {
                continue;
            }
            long x = 0;
            for (int j = i; j < n; ++j) {
                x = x * 10 + s.charAt(j) - '0';
                if (x > k) {
                    break;
                }
                f[i] = (int) ((f[i] + f[j + 1]) % mod);
            }
        }
        return f[0];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1416_Restore_The_Array _tcSol = new Solution1416_Restore_The_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1000\", k = 10000");
        try {
            String s = "1000";
            int k = 10000;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfArrays(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"1000\", k = 10");
        try {
            String s = "1000";
            int k = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfArrays(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"1317\", k = 2000");
        try {
            String s = "1317";
            int k = 2000;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfArrays(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();
    }
}
