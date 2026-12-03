import util.*;

class Solution0188_Best_Time_to_Buy_and_Sell_Stock_IV {
    private Integer[][][] f;
    private int[] prices;
    private int n;

    public int maxProfit(int k, int[] prices) {
        n = prices.length;
        this.prices = prices;
        f = new Integer[n][k + 1][2];
        return dfs(0, k, 0);
    }

    private int dfs(int i, int j, int k) {
        if (i >= n) {
            return 0;
        }
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        int ans = dfs(i + 1, j, k);
        if (k > 0) {
            ans = Math.max(ans, prices[i] + dfs(i + 1, j, 0));
        } else if (j > 0) {
            ans = Math.max(ans, -prices[i] + dfs(i + 1, j - 1, 1));
        }
        return f[i][j][k] = ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0188_Best_Time_to_Buy_and_Sell_Stock_IV _tcSol = new Solution0188_Best_Time_to_Buy_and_Sell_Stock_IV();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "k = 2, prices = [2,4,1]");
        try {
            int k = 2;
            int[] prices = new int[]{2, 4, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProfit(k, prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "k = 2, prices = [3,2,6,5,0,3]");
        try {
            int k = 2;
            int[] prices = new int[]{3, 2, 6, 5, 0, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProfit(k, prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}