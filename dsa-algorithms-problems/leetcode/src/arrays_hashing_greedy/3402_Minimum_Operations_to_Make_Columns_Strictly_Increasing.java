package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3402_Minimum_Operations_to_Make_Columns_Strictly_Increasing {
    public int minimumOperations(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int ans = 0;
        for (int j = 0; j < n; ++j) {
            int pre = -1;
            for (int i = 0; i < m; ++i) {
                int cur = grid[i][j];
                if (pre < cur) {
                    pre = cur;
                } else {
                    ++pre;
                    ans += pre - cur;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3402_Minimum_Operations_to_Make_Columns_Strictly_Increasing _tcSol = new Solution3402_Minimum_Operations_to_Make_Columns_Strictly_Increasing();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[3,2],[1,3],[3,4],[0,1]]");
        try {
            int[][] grid = new int[][]{new int[]{3, 2}, new int[]{1, 3}, new int[]{3, 4}, new int[]{0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[3,2,1],[2,1,0],[1,2,3]]");
        try {
            int[][] grid = new int[][]{new int[]{3, 2, 1}, new int[]{2, 1, 0}, new int[]{1, 2, 3}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}
