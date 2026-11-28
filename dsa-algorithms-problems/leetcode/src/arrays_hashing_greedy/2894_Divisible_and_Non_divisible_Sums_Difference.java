package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2894_Divisible_and_Non_divisible_Sums_Difference {
    public int differenceOfSums(int n, int m) {
        int ans = 0;
        for (int i = 1; i <= n; ++i) {
            ans += i % m == 0 ? -i : i;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2894_Divisible_and_Non_divisible_Sums_Difference _tcSol = new Solution2894_Divisible_and_Non_divisible_Sums_Difference();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 10, m = 3");
        try {
            int n = 10;
            int m = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.differenceOfSums(n, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "19");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 5, m = 6");
        try {
            int n = 5;
            int m = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.differenceOfSums(n, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 5, m = 1");
        try {
            int n = 5;
            int m = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.differenceOfSums(n, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-15");
        System.out.println();
    }
}