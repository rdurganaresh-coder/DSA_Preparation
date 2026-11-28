package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1706_Where_Will_the_Ball_Fall {
    private int m;
    private int n;
    private int[][] grid;

    public int[] findBall(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        int[] ans = new int[n];
        for (int j = 0; j < n; ++j) {
            ans[j] = dfs(0, j);
        }
        return ans;
    }

    private int dfs(int i, int j) {
        if (i == m) {
            return j;
        }
        if (j == 0 && grid[i][j] == -1) {
            return -1;
        }
        if (j == n - 1 && grid[i][j] == 1) {
            return -1;
        }
        if (grid[i][j] == 1 && grid[i][j + 1] == -1) {
            return -1;
        }
        if (grid[i][j] == -1 && grid[i][j - 1] == 1) {
            return -1;
        }
        return grid[i][j] == 1 ? dfs(i + 1, j + 1) : dfs(i + 1, j - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1706_Where_Will_the_Ball_Fall _tcSol = new Solution1706_Where_Will_the_Ball_Fall();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[1,1,1,-1,-1],[1,1,1,-1,-1],[-1,-1,-1,1,1],[1,1,1,1,-1],[-1,-1,-1,-1,-1]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 1, 1, -1, -1}, new int[]{1, 1, 1, -1, -1}, new int[]{-1, -1, -1, 1, 1}, new int[]{1, 1, 1, 1, -1}, new int[]{-1, -1, -1, -1, -1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBall(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,-1,-1,-1,-1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[-1]]");
        try {
            int[][] grid = new int[][]{new int[]{-1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBall(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "grid = [[1,1,1,1,1,1],[-1,-1,-1,-1,-1,-1],[1,1,1,1,1,1],[-1,-1,-1,-1,-1,-1]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 1, 1, 1, 1, 1}, new int[]{-1, -1, -1, -1, -1, -1}, new int[]{1, 1, 1, 1, 1, 1}, new int[]{-1, -1, -1, -1, -1, -1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBall(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,2,3,4,-1]");
        System.out.println();
    }
}