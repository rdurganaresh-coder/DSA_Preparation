package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3125_Maximum_Number_That_Makes_Result_of_Bitwise_AND_Zero {
    public long maxNumber(long n) {
        return (1L << (63 - Long.numberOfLeadingZeros(n))) - 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3125_Maximum_Number_That_Makes_Result_of_Bitwise_AND_Zero _tcSol = new Solution3125_Maximum_Number_That_Makes_Result_of_Bitwise_AND_Zero();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 7");
        try {
            long n = 7L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumber(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 9");
        try {
            long n = 9L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumber(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 17");
        try {
            long n = 17L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumber(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();
    }
}