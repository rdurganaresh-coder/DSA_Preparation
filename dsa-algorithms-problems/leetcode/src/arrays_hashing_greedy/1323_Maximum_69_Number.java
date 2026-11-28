package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1323_Maximum_69_Number {
    public int maximum69Number(int num) {
        return Integer.valueOf(String.valueOf(num).replaceFirst("6", "9"));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1323_Maximum_69_Number _tcSol = new Solution1323_Maximum_69_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 9669");
        try {
            int num = 9669;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximum69Number(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9969");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 9996");
        try {
            int num = 9996;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximum69Number(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9999");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = 9999");
        try {
            int num = 9999;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximum69Number(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9999");
        System.out.println();
    }
}