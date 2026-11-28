package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2110_Number_of_Smooth_Descent_Periods_of_a_Stock {
    public long getDescentPeriods(int[] prices) {
        long ans = 0;
        int n = prices.length;
        for (int i = 0, j = 0; i < n; i = j) {
            j = i + 1;
            while (j < n && prices[j - 1] - prices[j] == 1) {
                ++j;
            }
            int cnt = j - i;
            ans += (1L + cnt) * cnt / 2;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2110_Number_of_Smooth_Descent_Periods_of_a_Stock _tcSol = new Solution2110_Number_of_Smooth_Descent_Periods_of_a_Stock();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "prices = [3,2,1,4]");
        try {
            int[] prices = new int[]{3, 2, 1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getDescentPeriods(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "prices = [8,6,7,7]");
        try {
            int[] prices = new int[]{8, 6, 7, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getDescentPeriods(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "prices = [1]");
        try {
            int[] prices = new int[]{1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getDescentPeriods(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}