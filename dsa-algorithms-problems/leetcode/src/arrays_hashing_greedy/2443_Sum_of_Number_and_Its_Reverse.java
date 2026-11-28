package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2443_Sum_of_Number_and_Its_Reverse {
    public boolean sumOfNumberAndReverse(int num) {
        for (int x = 0; x <= num; ++x) {
            int k = x;
            int y = 0;
            while (k > 0) {
                y = y * 10 + k % 10;
                k /= 10;
            }
            if (x + y == num) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2443_Sum_of_Number_and_Its_Reverse _tcSol = new Solution2443_Sum_of_Number_and_Its_Reverse();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 443");
        try {
            int num = 443;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfNumberAndReverse(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 63");
        try {
            int num = 63;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfNumberAndReverse(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = 181");
        try {
            int num = 181;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfNumberAndReverse(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}