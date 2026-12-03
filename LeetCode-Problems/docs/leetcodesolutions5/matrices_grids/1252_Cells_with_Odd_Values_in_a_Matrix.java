import util.*;

class Solution1252_Cells_with_Odd_Values_in_a_Matrix {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] g = new int[m][n];
        for (int[] e : indices) {
            int r = e[0], c = e[1];
            for (int i = 0; i < m; ++i) {
                g[i][c]++;
            }
            for (int j = 0; j < n; ++j) {
                g[r][j]++;
            }
        }
        int ans = 0;
        for (int[] row : g) {
            for (int v : row) {
                ans += v % 2;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1252_Cells_with_Odd_Values_in_a_Matrix _tcSol = new Solution1252_Cells_with_Odd_Values_in_a_Matrix();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "m = 2, n = 3, indices = [[0,1],[1,1]]");
        try {
            int m = 2;
            int n = 3;
            int[][] indices = new int[][]{new int[]{0, 1}, new int[]{1, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.oddCells(m, n, indices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "m = 2, n = 2, indices = [[1,1],[0,0]]");
        try {
            int m = 2;
            int n = 2;
            int[][] indices = new int[][]{new int[]{1, 1}, new int[]{0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.oddCells(m, n, indices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}