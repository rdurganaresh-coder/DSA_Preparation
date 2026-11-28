package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2427_Number_of_Common_Factors_2 {
    public int commonFactors(int a, int b) {
        int g = gcd(a, b);
        int ans = 0;
        for (int x = 1; x * x <= g; ++x) {
            if (g % x == 0) {
                ++ans;
                if (x * x < g) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2427_Number_of_Common_Factors_2 _tcSol = new Solution2427_Number_of_Common_Factors_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "a = 12, b = 6");
        try {
            int a = 12;
            int b = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.commonFactors(a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "a = 25, b = 30");
        try {
            int a = 25;
            int b = 30;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.commonFactors(a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}