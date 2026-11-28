package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3099_Harshad_Number {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int s = 0;
        for (int y = x; y > 0; y /= 10) {
            s += y % 10;
        }
        return x % s == 0 ? s : -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3099_Harshad_Number _tcSol = new Solution3099_Harshad_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "x = 18");
        try {
            int x = 18;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfTheDigitsOfHarshadNumber(x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "x = 23");
        try {
            int x = 23;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfTheDigitsOfHarshadNumber(x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}