package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0507_Perfect_Number {
    public boolean checkPerfectNumber(int num) {
        if (num == 1) {
            return false;
        }
        int s = 1;
        for (int i = 2; i <= num / i; ++i) {
            if (num % i == 0) {
                s += i;
                if (i != num / i) {
                    s += num / i;
                }
            }
        }
        return s == num;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0507_Perfect_Number _tcSol = new Solution0507_Perfect_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 28");
        try {
            int num = 28;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkPerfectNumber(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 7");
        try {
            int num = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkPerfectNumber(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
