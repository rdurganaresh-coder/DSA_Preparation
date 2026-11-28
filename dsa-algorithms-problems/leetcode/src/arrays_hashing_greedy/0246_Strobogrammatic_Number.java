package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Solution0246_Strobogrammatic_Number {
    public boolean isStrobogrammatic(String num) {
        int[] d = new int[] {0, 1, -1, -1, -1, -1, 9, -1, 8, 6};
        for (int i = 0, j = num.length() - 1; i <= j; ++i, --j) {
            int a = num.charAt(i) - '0', b = num.charAt(j) - '0';
            if (d[a] != b) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0246_Strobogrammatic_Number _tcSol = new Solution0246_Strobogrammatic_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = \"69\"");
        try {
            String num = "69";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isStrobogrammatic(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = \"88\"");
        try {
            String num = "88";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isStrobogrammatic(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = \"962\"");
        try {
            String num = "962";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isStrobogrammatic(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}