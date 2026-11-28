package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2923_Find_Champion_I {
    public int findChampion(int[][] grid) {
        int n = grid.length;
        for (int i = 0;; ++i) {
            int cnt = 0;
            for (int j = 0; j < n; ++j) {
                if (i != j && grid[i][j] == 1) {
                    ++cnt;
                }
            }
            if (cnt == n - 1) {
                return i;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2923_Find_Champion_I _tcSol = new Solution2923_Find_Champion_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[0,1],[0,0]]");
        try {
            int[][] grid = new int[][]{new int[]{0, 1}, new int[]{0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findChampion(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[0,0,1],[1,0,1],[0,0,0]]");
        try {
            int[][] grid = new int[][]{new int[]{0, 0, 1}, new int[]{1, 0, 1}, new int[]{0, 0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findChampion(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}