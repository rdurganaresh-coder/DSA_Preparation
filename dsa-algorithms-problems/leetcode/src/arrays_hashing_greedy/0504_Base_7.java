package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0504_Base_7 {
    public String convertToBase7(int num) {
        if (num == 0) {
            return "0";
        }
        if (num < 0) {
            return "-" + convertToBase7(-num);
        }
        StringBuilder sb = new StringBuilder();
        while (num != 0) {
            sb.append(num % 7);
            num /= 7;
        }
        return sb.reverse().toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0504_Base_7 _tcSol = new Solution0504_Base_7();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 100");
        try {
            int num = 100;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertToBase7(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"202\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = -7");
        try {
            int num = -7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertToBase7(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"-10\"");
        System.out.println();
    }
}