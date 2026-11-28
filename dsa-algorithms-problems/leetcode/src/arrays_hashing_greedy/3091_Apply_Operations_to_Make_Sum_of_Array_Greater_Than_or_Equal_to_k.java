package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3091_Apply_Operations_to_Make_Sum_of_Array_Greater_Than_or_Equal_to_k {
    public int minOperations(int k) {
        int ans = k;
        for (int a = 0; a < k; ++a) {
            int x = a + 1;
            int b = (k + x - 1) / x - 1;
            ans = Math.min(ans, a + b);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3091_Apply_Operations_to_Make_Sum_of_Array_Greater_Than_or_Equal_to_k _tcSol = new Solution3091_Apply_Operations_to_Make_Sum_of_Array_Greater_Than_or_Equal_to_k();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "k = 11");
        try {
            int k = 11;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "k = 1");
        try {
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}