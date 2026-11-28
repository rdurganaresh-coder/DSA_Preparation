package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0066_Plus_One {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        for (int i = n - 1; i >= 0; --i) {
            ++digits[i];
            digits[i] %= 10;
            if (digits[i] != 0) {
                return digits;
            }
        }
        digits = new int[n + 1];
        digits[0] = 1;
        return digits;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0066_Plus_One _tcSol = new Solution0066_Plus_One();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "digits = [1,2,3]");
        try {
            int[] digits = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.plusOne(digits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "digits = [4,3,2,1]");
        try {
            int[] digits = new int[]{4, 3, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.plusOne(digits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,3,2,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "digits = [9]");
        try {
            int[] digits = new int[]{9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.plusOne(digits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,0]");
        System.out.println();
    }
}