import util.*;

class Solution0122_Best_Time_to_Buy_and_Sell_Stock_II {
    public int maxProfit(int[] prices) {
        int ans = 0;
        for (int i = 1; i < prices.length; ++i) {
            ans += Math.max(0, prices[i] - prices[i - 1]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0122_Best_Time_to_Buy_and_Sell_Stock_II _tcSol = new Solution0122_Best_Time_to_Buy_and_Sell_Stock_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "prices = [7,1,5,3,6,4]");
        try {
            int[] prices = new int[]{7, 1, 5, 3, 6, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProfit(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "prices = [1,2,3,4,5]");
        try {
            int[] prices = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProfit(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "prices = [7,6,4,3,1]");
        try {
            int[] prices = new int[]{7, 6, 4, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProfit(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}