package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2291_Maximum_Profit_From_Trading_Stocks_2 {
    public int maximumProfit(int[] present, int[] future, int budget) {
        int n = present.length;
        int[] f = new int[budget + 1];
        for (int i = 0; i < n; ++i) {
            int a = present[i], b = future[i];
            for (int j = budget; j >= a; --j) {
                f[j] = Math.max(f[j], f[j - a] + b - a);
            }
        }
        return f[budget];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2291_Maximum_Profit_From_Trading_Stocks_2 _tcSol = new Solution2291_Maximum_Profit_From_Trading_Stocks_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "present = [5,4,6,2,3], future = [8,5,4,3,5], budget = 10");
        try {
            int[] present = new int[]{5, 4, 6, 2, 3};
            int[] future = new int[]{8, 5, 4, 3, 5};
            int budget = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProfit(present, future, budget)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "present = [2,2,5], future = [3,4,10], budget = 6");
        try {
            int[] present = new int[]{2, 2, 5};
            int[] future = new int[]{3, 4, 10};
            int budget = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProfit(present, future, budget)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "present = [3,3,12], future = [0,3,15], budget = 10");
        try {
            int[] present = new int[]{3, 3, 12};
            int[] future = new int[]{0, 3, 15};
            int budget = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProfit(present, future, budget)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}