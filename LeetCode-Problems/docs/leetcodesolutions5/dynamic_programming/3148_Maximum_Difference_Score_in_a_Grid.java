import util.*;

class Solution3148_Maximum_Difference_Score_in_a_Grid {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size(), n = grid.get(0).size();
        final int inf = 1 << 30;
        int ans = -inf;
        int[][] f = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int mi = inf;
                if (i > 0) {
                    mi = Math.min(mi, f[i - 1][j]);
                }
                if (j > 0) {
                    mi = Math.min(mi, f[i][j - 1]);
                }
                ans = Math.max(ans, grid.get(i).get(j) - mi);
                f[i][j] = Math.min(grid.get(i).get(j), mi);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3148_Maximum_Difference_Score_in_a_Grid _tcSol = new Solution3148_Maximum_Difference_Score_in_a_Grid();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[9,5,7,3],[8,9,6,1],[6,7,14,3],[2,5,3,1]]");
        try {
            List<List<Integer>> grid = LeetCodeUtils.list(LeetCodeUtils.list(9, 5, 7, 3), LeetCodeUtils.list(8, 9, 6, 1), LeetCodeUtils.list(6, 7, 14, 3), LeetCodeUtils.list(2, 5, 3, 1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[4,3,2],[3,2,1]]");
        try {
            List<List<Integer>> grid = LeetCodeUtils.list(LeetCodeUtils.list(4, 3, 2), LeetCodeUtils.list(3, 2, 1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}