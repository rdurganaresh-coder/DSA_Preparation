package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1492_The_kth_Factor_of_n_2 {
    public int kthFactor(int n, int k) {
        int i = 1;
        for (; i < n / i; ++i) {
            if (n % i == 0 && (--k == 0)) {
                return i;
            }
        }
        if (i * i != n) {
            --i;
        }
        for (; i > 0; --i) {
            if (n % (n / i) == 0 && (--k == 0)) {
                return n / i;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1492_The_kth_Factor_of_n_2 _tcSol = new Solution1492_The_kth_Factor_of_n_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 12, k = 3");
        try {
            int n = 12;
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthFactor(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 7, k = 2");
        try {
            int n = 7;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthFactor(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 4, k = 4");
        try {
            int n = 4;
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthFactor(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}