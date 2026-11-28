package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0201_Bitwise_AND_of_Numbers_Range {
    public int rangeBitwiseAnd(int left, int right) {
        while (left < right) {
            right &= (right - 1);
        }
        return right;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0201_Bitwise_AND_of_Numbers_Range _tcSol = new Solution0201_Bitwise_AND_of_Numbers_Range();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "left = 5, right = 7");
        try {
            int left = 5;
            int right = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rangeBitwiseAnd(left, right)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "left = 0, right = 0");
        try {
            int left = 0;
            int right = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rangeBitwiseAnd(left, right)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "left = 1, right = 2147483647");
        try {
            int left = 1;
            int right = 2147483647;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rangeBitwiseAnd(left, right)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}