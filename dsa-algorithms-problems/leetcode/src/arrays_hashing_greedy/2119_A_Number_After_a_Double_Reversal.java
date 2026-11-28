package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2119_A_Number_After_a_Double_Reversal {
    public boolean isSameAfterReversals(int num) {
        return num == 0 || num % 10 != 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2119_A_Number_After_a_Double_Reversal _tcSol = new Solution2119_A_Number_After_a_Double_Reversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 526");
        try {
            int num = 526;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSameAfterReversals(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 1800");
        try {
            int num = 1800;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSameAfterReversals(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = 0");
        try {
            int num = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSameAfterReversals(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}