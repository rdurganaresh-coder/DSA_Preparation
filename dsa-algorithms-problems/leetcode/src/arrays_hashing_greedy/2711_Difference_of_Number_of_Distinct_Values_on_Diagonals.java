package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2711_Difference_of_Number_of_Distinct_Values_on_Diagonals {
    public int[][] differenceOfDistinctValues(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] ans = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int x = i, y = j;
                Set<Integer> s = new HashSet<>();
                while (x > 0 && y > 0) {
                    s.add(grid[--x][--y]);
                }
                int tl = s.size();
                x = i;
                y = j;
                s.clear();
                while (x < m - 1 && y < n - 1) {
                    s.add(grid[++x][++y]);
                }
                int br = s.size();
                ans[i][j] = Math.abs(tl - br);
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int[][] differenceOfDistinctValues(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution2711_Difference_of_Number_of_Distinct_Values_on_Diagonals (unsupported types (int[][] differenceOfDistinctValues(...)))");
        try {
            Solution2711_Difference_of_Number_of_Distinct_Values_on_Diagonals _tcSol = new Solution2711_Difference_of_Number_of_Distinct_Values_on_Diagonals();
            Object _res = _tcSol.differenceOfDistinctValues(new int[0][0]);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}