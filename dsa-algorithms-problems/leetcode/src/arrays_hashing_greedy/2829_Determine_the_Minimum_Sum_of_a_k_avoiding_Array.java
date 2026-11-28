package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2829_Determine_the_Minimum_Sum_of_a_k_avoiding_Array {
    public int minimumSum(int n, int k) {
        int s = 0, i = 1;
        boolean[] vis = new boolean[n + k + 1];
        while (n-- > 0) {
            while (vis[i]) {
                ++i;
            }
            if (k >= i) {
                vis[k - i] = true;
            }
            s += i++;
        }
        return s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2829_Determine_the_Minimum_Sum_of_a_k_avoiding_Array _tcSol = new Solution2829_Determine_the_Minimum_Sum_of_a_k_avoiding_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 5, k = 4");
        try {
            int n = 5;
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSum(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "18");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 2, k = 6");
        try {
            int n = 2;
            int k = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSum(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
