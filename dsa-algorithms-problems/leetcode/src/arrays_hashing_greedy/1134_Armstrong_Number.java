package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1134_Armstrong_Number {
    public boolean isArmstrong(int n) {
        int k = (n + "").length();
        int s = 0;
        for (int x = n; x > 0; x /= 10) {
            s += Math.pow(x % 10, k);
        }
        return s == n;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1134_Armstrong_Number _tcSol = new Solution1134_Armstrong_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 153");
        try {
            int n = 153;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isArmstrong(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 123");
        try {
            int n = 123;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isArmstrong(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}