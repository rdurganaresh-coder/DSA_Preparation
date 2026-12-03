import util.*;

class Solution3276_Select_Cells_in_Grid_With_Maximum_Score {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size();
        int mx = 0;
        boolean[][] g = new boolean[101][m + 1];
        for (int i = 0; i < m; ++i) {
            for (int x : grid.get(i)) {
                g[x][i] = true;
                mx = Math.max(mx, x);
            }
        }
        int[][] f = new int[mx + 1][1 << m];
        for (int i = 1; i <= mx; ++i) {
            for (int j = 0; j < 1 << m; ++j) {
                f[i][j] = f[i - 1][j];
                for (int k = 0; k < m; ++k) {
                    if (g[i][k] && (j >> k & 1) == 1) {
                        f[i][j] = Math.max(f[i][j], f[i - 1][j ^ 1 << k] + i);
                    }
                }
            }
        }
        return f[mx][(1 << m) - 1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3276_Select_Cells_in_Grid_With_Maximum_Score _tcSol = new Solution3276_Select_Cells_in_Grid_With_Maximum_Score();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[1,2,3],[4,3,2],[1,1,1]]");
        try {
            List<List<Integer>> grid = LeetCodeUtils.list(LeetCodeUtils.list(1, 2, 3), LeetCodeUtils.list(4, 3, 2), LeetCodeUtils.list(1, 1, 1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[8,7,6],[8,3,2]]");
        try {
            List<List<Integer>> grid = LeetCodeUtils.list(LeetCodeUtils.list(8, 7, 6), LeetCodeUtils.list(8, 3, 2));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();
    }
}
