package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0476_Number_Complement {
    public int findComplement(int num) {
        return num ^ ((1 << (32 - Integer.numberOfLeadingZeros(num))) - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0476_Number_Complement _tcSol = new Solution0476_Number_Complement();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 5");
        try {
            int num = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findComplement(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 1");
        try {
            int num = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findComplement(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}