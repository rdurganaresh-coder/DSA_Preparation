package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0709_To_Lower_Case {
    public String toLowerCase(String s) {
        char[] cs = s.toCharArray();
        for (int i = 0; i < cs.length; ++i) {
            if (cs[i] >= 'A' && cs[i] <= 'Z') {
                cs[i] |= 32;
            }
        }
        return String.valueOf(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0709_To_Lower_Case _tcSol = new Solution0709_To_Lower_Case();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"Hello\"");
        try {
            String s = "Hello";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.toLowerCase(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"hello\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"here\"");
        try {
            String s = "here";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.toLowerCase(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"here\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"LOVELY\"");
        try {
            String s = "LOVELY";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.toLowerCase(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"lovely\"");
        System.out.println();
    }
}