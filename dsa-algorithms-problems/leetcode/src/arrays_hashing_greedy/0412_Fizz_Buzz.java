package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

class Solution0412_Fizz_Buzz {
    public List<String> fizzBuzz(int n) {
        List<String> ans = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            String s = "";
            if (i % 3 == 0) {
                s += "Fizz";
            }
            if (i % 5 == 0) {
                s += "Buzz";
            }
            if (s.length() == 0) {
                s += i;
            }
            ans.add(s);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0412_Fizz_Buzz _tcSol = new Solution0412_Fizz_Buzz();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3");
        try {
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fizzBuzz(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"1\",\"2\",\"Fizz\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 5");
        try {
            int n = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fizzBuzz(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"1\",\"2\",\"Fizz\",\"4\",\"Buzz\"]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 15");
        try {
            int n = 15;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fizzBuzz(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"1\",\"2\",\"Fizz\",\"4\",\"Buzz\",\"Fizz\",\"7\",\"8\",\"Fizz\",\"Buzz\",\"11\",\"Fizz\",\"13\",\"14\",\"FizzBuzz\"]");
        System.out.println();
    }
}