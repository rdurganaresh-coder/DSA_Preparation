package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2706_Buy_Two_Chocolates {
    public int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        int cost = prices[0] + prices[1];
        return money < cost ? money : money - cost;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2706_Buy_Two_Chocolates _tcSol = new Solution2706_Buy_Two_Chocolates();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "prices = [1,2,2], money = 3");
        try {
            int[] prices = new int[]{1, 2, 2};
            int money = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.buyChoco(prices, money)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "prices = [3,2,3], money = 3");
        try {
            int[] prices = new int[]{3, 2, 3};
            int money = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.buyChoco(prices, money)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}