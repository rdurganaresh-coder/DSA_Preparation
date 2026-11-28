package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2412_Minimum_Money_Required_Before_Transactions {
    public long minimumMoney(int[][] transactions) {
        long s = 0;
        for (var e : transactions) {
            s += Math.max(0, e[0] - e[1]);
        }
        long ans = 0;
        for (var e : transactions) {
            if (e[0] > e[1]) {
                ans = Math.max(ans, s + e[1]);
            } else {
                ans = Math.max(ans, s + e[0]);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2412_Minimum_Money_Required_Before_Transactions _tcSol = new Solution2412_Minimum_Money_Required_Before_Transactions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "transactions = [[2,1],[5,0],[4,2]]");
        try {
            int[][] transactions = new int[][]{new int[]{2, 1}, new int[]{5, 0}, new int[]{4, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumMoney(transactions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "transactions = [[3,0],[0,3]]");
        try {
            int[][] transactions = new int[][]{new int[]{3, 0}, new int[]{0, 3}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumMoney(transactions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}