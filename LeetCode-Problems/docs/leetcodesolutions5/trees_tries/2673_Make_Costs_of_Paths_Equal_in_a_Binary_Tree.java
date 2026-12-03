import util.*;

class Solution2673_Make_Costs_of_Paths_Equal_in_a_Binary_Tree {
    public int minIncrements(int n, int[] cost) {
        int ans = 0;
        for (int i = n >> 1; i > 0; --i) {
            int l = i << 1, r = i << 1 | 1;
            ans += Math.abs(cost[l - 1] - cost[r - 1]);
            cost[i - 1] += Math.max(cost[l - 1], cost[r - 1]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2673_Make_Costs_of_Paths_Equal_in_a_Binary_Tree _tcSol = new Solution2673_Make_Costs_of_Paths_Equal_in_a_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 7, cost = [1,5,2,2,3,3,1]");
        try {
            int n = 7;
            int[] cost = new int[]{1, 5, 2, 2, 3, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minIncrements(n, cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3, cost = [5,3,3]");
        try {
            int n = 3;
            int[] cost = new int[]{5, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minIncrements(n, cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}