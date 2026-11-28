package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3128_Right_Triangles {
    public long numberOfRightTriangles(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] rows = new int[m];
        int[] cols = new int[n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                rows[i] += grid[i][j];
                cols[j] += grid[i][j];
            }
        }
        long ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    ans += (rows[i] - 1) * (cols[j] - 1);
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3128_Right_Triangles _tcSol = new Solution3128_Right_Triangles();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[0,1,0],[0,1,1],[0,1,0]]");
        try {
            int[][] grid = new int[][]{new int[]{0, 1, 0}, new int[]{0, 1, 1}, new int[]{0, 1, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfRightTriangles(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[1,0,0,0],[0,1,0,1],[1,0,0,0]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 0, 0, 0}, new int[]{0, 1, 0, 1}, new int[]{1, 0, 0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfRightTriangles(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "grid = [[1,0,1],[1,0,0],[1,0,0]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 0, 1}, new int[]{1, 0, 0}, new int[]{1, 0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfRightTriangles(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}