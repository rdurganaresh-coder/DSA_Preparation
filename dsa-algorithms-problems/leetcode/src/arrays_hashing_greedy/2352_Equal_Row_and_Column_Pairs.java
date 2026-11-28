package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2352_Equal_Row_and_Column_Pairs {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                int ok = 1;
                for (int k = 0; k < n; ++k) {
                    if (grid[i][k] != grid[k][j]) {
                        ok = 0;
                        break;
                    }
                }
                ans += ok;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2352_Equal_Row_and_Column_Pairs _tcSol = new Solution2352_Equal_Row_and_Column_Pairs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[3,2,1],[1,7,6],[2,7,7]]");
        try {
            int[][] grid = new int[][]{new int[]{3, 2, 1}, new int[]{1, 7, 6}, new int[]{2, 7, 7}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.equalPairs(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]");
        try {
            int[][] grid = new int[][]{new int[]{3, 1, 2, 2}, new int[]{1, 4, 4, 5}, new int[]{2, 4, 2, 2}, new int[]{2, 4, 2, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.equalPairs(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}