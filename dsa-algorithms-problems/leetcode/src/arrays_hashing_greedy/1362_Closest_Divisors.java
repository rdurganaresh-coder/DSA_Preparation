package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1362_Closest_Divisors {
    public int[] closestDivisors(int num) {
        int[] a = f(num + 1);
        int[] b = f(num + 2);
        return Math.abs(a[0] - a[1]) < Math.abs(b[0] - b[1]) ? a : b;
    }

    private int[] f(int x) {
        for (int i = (int) Math.sqrt(x);; --i) {
            if (x % i == 0) {
                return new int[] {i, x / i};
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1362_Closest_Divisors _tcSol = new Solution1362_Closest_Divisors();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 8");
        try {
            int num = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestDivisors(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 123");
        try {
            int num = 123;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestDivisors(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,25]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = 999");
        try {
            int num = 999;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestDivisors(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[40,25]");
        System.out.println();
    }
}