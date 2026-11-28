package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1881_Maximum_Value_after_Insertion {
    public String maxValue(String n, int x) {
        int i = 0;
        if (n.charAt(0) == '-') {
            ++i;
            while (i < n.length() && n.charAt(i) - '0' <= x) {
                ++i;
            }
        } else {
            while (i < n.length() && n.charAt(i) - '0' >= x) {
                ++i;
            }
        }
        return n.substring(0, i) + x + n.substring(i);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1881_Maximum_Value_after_Insertion _tcSol = new Solution1881_Maximum_Value_after_Insertion();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = \"99\", x = 9");
        try {
            String n = "99";
            int x = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxValue(n, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"999\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = \"-13\", x = 2");
        try {
            String n = "-13";
            int x = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxValue(n, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"-123\"");
        System.out.println();
    }
}
