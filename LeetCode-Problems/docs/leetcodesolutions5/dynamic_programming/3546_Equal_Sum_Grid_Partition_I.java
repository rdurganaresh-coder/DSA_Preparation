import util.*;

class Solution3546_Equal_Sum_Grid_Partition_I {
    public boolean canPartitionGrid(int[][] grid) {
        long s = 0;
        for (var row : grid) {
            for (int x : row) {
                s += x;
            }
        }
        if (s % 2 != 0) {
            return false;
        }
        int m = grid.length, n = grid[0].length;
        long pre = 0;
        for (int i = 0; i < m; ++i) {
            for (int x : grid[i]) {
                pre += x;
            }
            if (pre * 2 == s && i < m - 1) {
                return true;
            }
        }
        pre = 0;
        for (int j = 0; j < n; ++j) {
            for (int i = 0; i < m; ++i) {
                pre += grid[i][j];
            }
            if (pre * 2 == s && j < n - 1) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3546_Equal_Sum_Grid_Partition_I _tcSol = new Solution3546_Equal_Sum_Grid_Partition_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[1,4],[2,3]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 4}, new int[]{2, 3}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPartitionGrid(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[1,3],[2,4]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 3}, new int[]{2, 4}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPartitionGrid(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}