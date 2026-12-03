import util.*;

class Solution0063_Unique_Paths_II {
    private Integer[][] f;
    private int[][] obstacleGrid;
    private int m;
    private int n;

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        m = obstacleGrid.length;
        n = obstacleGrid[0].length;
        this.obstacleGrid = obstacleGrid;
        f = new Integer[m][n];
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        if (i >= m || j >= n || obstacleGrid[i][j] == 1) {
            return 0;
        }
        if (i == m - 1 && j == n - 1) {
            return 1;
        }
        if (f[i][j] == null) {
            f[i][j] = dfs(i + 1, j) + dfs(i, j + 1);
        }
        return f[i][j];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0063_Unique_Paths_II _tcSol = new Solution0063_Unique_Paths_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]");
        try {
            int[][] obstacleGrid = new int[][]{new int[]{0, 0, 0}, new int[]{0, 1, 0}, new int[]{0, 0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uniquePathsWithObstacles(obstacleGrid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "obstacleGrid = [[0,1],[0,0]]");
        try {
            int[][] obstacleGrid = new int[][]{new int[]{0, 1}, new int[]{0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uniquePathsWithObstacles(obstacleGrid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}