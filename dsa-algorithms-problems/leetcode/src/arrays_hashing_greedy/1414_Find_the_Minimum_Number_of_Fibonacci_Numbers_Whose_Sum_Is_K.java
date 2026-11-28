package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1414_Find_the_Minimum_Number_of_Fibonacci_Numbers_Whose_Sum_Is_K {
    public int findMinFibonacciNumbers(int k) {
        int a = 1, b = 1;
        while (b <= k) {
            int c = a + b;
            a = b;
            b = c;
        }
        int ans = 0;
        while (k > 0) {
            if (k >= b) {
                k -= b;
                ++ans;
            }
            int c = b - a;
            b = a;
            a = c;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1414_Find_the_Minimum_Number_of_Fibonacci_Numbers_Whose_Sum_Is_K _tcSol = new Solution1414_Find_the_Minimum_Number_of_Fibonacci_Numbers_Whose_Sum_Is_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "k = 7");
        try {
            int k = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinFibonacciNumbers(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "k = 10");
        try {
            int k = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinFibonacciNumbers(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "k = 19");
        try {
            int k = 19;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinFibonacciNumbers(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}