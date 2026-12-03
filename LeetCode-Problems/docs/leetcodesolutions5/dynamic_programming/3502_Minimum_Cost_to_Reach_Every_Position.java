import util.*;

class Solution3502_Minimum_Cost_to_Reach_Every_Position {
    public int[] minCosts(int[] cost) {
        int n = cost.length;
        int[] ans = new int[n];
        int mi = cost[0];
        for (int i = 0; i < n; ++i) {
            mi = Math.min(mi, cost[i]);
            ans[i] = mi;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3502_Minimum_Cost_to_Reach_Every_Position _tcSol = new Solution3502_Minimum_Cost_to_Reach_Every_Position();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "cost = [5,3,4,1,3,2]");
        try {
            int[] cost = new int[]{5, 3, 4, 1, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCosts(cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,3,3,1,1,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "cost = [1,2,4,6,7]");
        try {
            int[] cost = new int[]{1, 2, 4, 6, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCosts(cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,1,1,1]");
        System.out.println();
    }
}