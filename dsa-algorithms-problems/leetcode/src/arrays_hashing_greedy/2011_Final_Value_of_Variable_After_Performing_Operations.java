package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2011_Final_Value_of_Variable_After_Performing_Operations {
    public int finalValueAfterOperations(String[] operations) {
        int ans = 0;
        for (var s : operations) {
            ans += (s.charAt(1) == '+' ? 1 : -1);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2011_Final_Value_of_Variable_After_Performing_Operations _tcSol = new Solution2011_Final_Value_of_Variable_After_Performing_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "operations = [\"--X\",\"X++\",\"X++\"]");
        try {
            String[] operations = new String[]{"--X", "X++", "X++"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.finalValueAfterOperations(operations)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "operations = [\"++X\",\"++X\",\"X++\"]");
        try {
            String[] operations = new String[]{"++X", "++X", "X++"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.finalValueAfterOperations(operations)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "operations = [\"X++\",\"++X\",\"--X\",\"X--\"]");
        try {
            String[] operations = new String[]{"X++", "++X", "--X", "X--"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.finalValueAfterOperations(operations)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}