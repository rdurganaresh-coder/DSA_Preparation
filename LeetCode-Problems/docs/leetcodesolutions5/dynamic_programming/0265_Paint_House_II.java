import util.*;

class Solution0265_Paint_House_II {
    public int minCostII(int[][] costs) {
        int n = costs.length, k = costs[0].length;
        int[] f = costs[0].clone();
        for (int i = 1; i < n; ++i) {
            int[] g = costs[i].clone();
            for (int j = 0; j < k; ++j) {
                int t = Integer.MAX_VALUE;
                for (int h = 0; h < k; ++h) {
                    if (h != j) {
                        t = Math.min(t, f[h]);
                    }
                }
                g[j] += t;
            }
            f = g;
        }
        return Arrays.stream(f).min().getAsInt();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0265_Paint_House_II _tcSol = new Solution0265_Paint_House_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "costs = [[1,5,3],[2,9,4]]");
        try {
            int[][] costs = new int[][]{new int[]{1, 5, 3}, new int[]{2, 9, 4}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCostII(costs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "costs = [[1,3],[2,4]]");
        try {
            int[][] costs = new int[][]{new int[]{1, 3}, new int[]{2, 4}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCostII(costs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}