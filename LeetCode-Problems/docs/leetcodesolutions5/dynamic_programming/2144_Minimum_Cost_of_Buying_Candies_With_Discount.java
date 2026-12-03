import util.*;

class Solution2144_Minimum_Cost_of_Buying_Candies_With_Discount {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int ans = 0;
        for (int i = cost.length - 1; i >= 0; i -= 3) {
            ans += cost[i];
            if (i > 0) {
                ans += cost[i - 1];
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2144_Minimum_Cost_of_Buying_Candies_With_Discount _tcSol = new Solution2144_Minimum_Cost_of_Buying_Candies_With_Discount();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "cost = [1,2,3]");
        try {
            int[] cost = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumCost(cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "cost = [6,5,7,9,2,2]");
        try {
            int[] cost = new int[]{6, 5, 7, 9, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumCost(cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "23");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "cost = [5,5]");
        try {
            int[] cost = new int[]{5, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumCost(cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}