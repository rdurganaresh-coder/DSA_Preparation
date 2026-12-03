import util.*;

class Solution1582_Special_Positions_in_a_Binary_Matrix {
    public int numSpecial(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] rows = new int[m];
        int[] cols = new int[n];

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                rows[i] += mat[i][j];
                cols[j] += mat[i][j];
            }
        }

        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mat[i][j] == 1 && rows[i] == 1 && cols[j] == 1) {
                    ans++;
                }
            }
        }

        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1582_Special_Positions_in_a_Binary_Matrix _tcSol = new Solution1582_Special_Positions_in_a_Binary_Matrix();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "mat = [[1,0,0],[0,0,1],[1,0,0]]");
        try {
            int[][] mat = new int[][]{new int[]{1, 0, 0}, new int[]{0, 0, 1}, new int[]{1, 0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSpecial(mat)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "mat = [[1,0,0],[0,1,0],[0,0,1]]");
        try {
            int[][] mat = new int[][]{new int[]{1, 0, 0}, new int[]{0, 1, 0}, new int[]{0, 0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSpecial(mat)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
