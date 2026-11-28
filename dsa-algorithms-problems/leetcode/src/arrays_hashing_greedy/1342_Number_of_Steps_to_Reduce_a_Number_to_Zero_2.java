package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1342_Number_of_Steps_to_Reduce_a_Number_to_Zero_2 {

    public int numberOfSteps(int num) {
        if (num == 0) {
            return 0;
        }
        return 1 + numberOfSteps((num & 1) == 0 ? num >> 1 : num - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1342_Number_of_Steps_to_Reduce_a_Number_to_Zero_2 _tcSol = new Solution1342_Number_of_Steps_to_Reduce_a_Number_to_Zero_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 14");
        try {
            int num = 14;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSteps(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 8");
        try {
            int num = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSteps(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = 123");
        try {
            int num = 123;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSteps(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}