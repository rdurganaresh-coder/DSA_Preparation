package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Solution0029_Divide_Two_Integers {
    public int divide(int a, int b) {
        if (b == 1) {
            return a;
        }
        if (a == Integer.MIN_VALUE && b == -1) {
            return Integer.MAX_VALUE;
        }
        boolean sign = (a > 0 && b > 0) || (a < 0 && b < 0);
        a = a > 0 ? -a : a;
        b = b > 0 ? -b : b;
        int ans = 0;
        while (a <= b) {
            int x = b;
            int cnt = 1;
            while (x >= (Integer.MIN_VALUE >> 1) && a <= (x << 1)) {
                x <<= 1;
                cnt <<= 1;
            }
            ans += cnt;
            a -= x;
        }
        return sign ? ans : -ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0029_Divide_Two_Integers _tcSol = new Solution0029_Divide_Two_Integers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "dividend = 10, divisor = 3");
        try {
            int a = 10;
            int b = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.divide(a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "dividend = 7, divisor = -3");
        try {
            int a = 7;
            int b = -3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.divide(a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-2");
        System.out.println();
    }
}