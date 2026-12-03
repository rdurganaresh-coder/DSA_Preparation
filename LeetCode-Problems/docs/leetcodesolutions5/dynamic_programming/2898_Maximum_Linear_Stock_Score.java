import util.*;

class Solution2898_Maximum_Linear_Stock_Score {
    public long maxScore(int[] prices) {
        Map<Integer, Long> cnt = new HashMap<>();
        for (int i = 0; i < prices.length; ++i) {
            cnt.merge(prices[i] - i, (long) prices[i], Long::sum);
        }
        long ans = 0;
        for (long v : cnt.values()) {
            ans = Math.max(ans, v);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2898_Maximum_Linear_Stock_Score _tcSol = new Solution2898_Maximum_Linear_Stock_Score();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "prices = [1,5,3,7,8]");
        try {
            int[] prices = new int[]{1, 5, 3, 7, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "prices = [5,6,7,8,9]");
        try {
            int[] prices = new int[]{5, 6, 7, 8, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(prices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "35");
        System.out.println();
    }
}