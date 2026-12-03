import util.*;

class Solution0309_Best_Time_to_Buy_and_Sell_Stock_with_Cooldown {
    private int[] prices;
    private Integer[][] f;

    public int maxProfit(int[] prices) {
        this.prices = prices;
        f = new Integer[prices.length][2];
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        if (i >= prices.length) {
            return 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = dfs(i + 1, j);
        if (j > 0) {
            ans = Math.max(ans, prices[i] + dfs(i + 2, 0));
        } else {
            ans = Math.max(ans, -prices[i] + dfs(i + 1, 1));
        }
        return f[i][j] = ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0309_Best_Time_to_Buy_and_Sell_Stock_with_Cooldown _tcSol = new Solution0309_Best_Time_to_Buy_and_Sell_Stock_with_Cooldown();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "prices = [1,2,3,0,2]");
        try {
            int[] prices = new int[]{1, 2, 3, 0, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProfit(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "prices = [1]");
        try {
            int[] prices = new int[]{1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProfit(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
