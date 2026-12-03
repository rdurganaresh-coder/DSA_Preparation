import util.*;

class Solution3239_Minimum_Number_of_Flips_to_Make_Binary_Grid_Palindromic_I {
    public int minFlips(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int cnt1 = 0, cnt2 = 0;
        for (var row : grid) {
            for (int j = 0; j < n / 2; ++j) {
                if (row[j] != row[n - j - 1]) {
                    ++cnt1;
                }
            }
        }
        for (int j = 0; j < n; ++j) {
            for (int i = 0; i < m / 2; ++i) {
                if (grid[i][j] != grid[m - i - 1][j]) {
                    ++cnt2;
                }
            }
        }
        return Math.min(cnt1, cnt2);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3239_Minimum_Number_of_Flips_to_Make_Binary_Grid_Palindromic_I _tcSol = new Solution3239_Minimum_Number_of_Flips_to_Make_Binary_Grid_Palindromic_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[1,0,0],[0,0,0],[0,0,1]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 0, 0}, new int[]{0, 0, 0}, new int[]{0, 0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minFlips(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[0,1],[0,1],[0,0]]");
        try {
            int[][] grid = new int[][]{new int[]{0, 1}, new int[]{0, 1}, new int[]{0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minFlips(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "grid = [[1],[0]]");
        try {
            int[][] grid = new int[][]{new int[]{1}, new int[]{0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minFlips(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
