package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3178_Find_the_Child_Who_Has_the_Ball_After_K_Seconds {
    public int numberOfChild(int n, int k) {
        int mod = k % (n - 1);
        k /= (n - 1);
        return k % 2 == 1 ? n - mod - 1 : mod;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3178_Find_the_Child_Who_Has_the_Ball_After_K_Seconds _tcSol = new Solution3178_Find_the_Child_Who_Has_the_Ball_After_K_Seconds();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3, k = 5");
        try {
            int n = 3;
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfChild(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 5, k = 6");
        try {
            int n = 5;
            int k = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfChild(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 4, k = 2");
        try {
            int n = 4;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfChild(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}