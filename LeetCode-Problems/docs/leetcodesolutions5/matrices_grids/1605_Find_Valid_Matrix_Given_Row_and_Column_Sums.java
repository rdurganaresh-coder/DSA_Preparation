import util.*;

class Solution1605_Find_Valid_Matrix_Given_Row_and_Column_Sums {
    public int[][] restoreMatrix(int[] rowSum, int[] colSum) {
        int m = rowSum.length;
        int n = colSum.length;
        int[][] ans = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int x = Math.min(rowSum[i], colSum[j]);
                ans[i][j] = x;
                rowSum[i] -= x;
                colSum[j] -= x;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1605_Find_Valid_Matrix_Given_Row_and_Column_Sums _tcSol = new Solution1605_Find_Valid_Matrix_Given_Row_and_Column_Sums();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "rowSum = [3,8], colSum = [4,7]");
        try {
            int[] rowSum = new int[]{3, 8};
            int[] colSum = new int[]{4, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.restoreMatrix(rowSum, colSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[3,0], [1,7]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "rowSum = [5,7,10], colSum = [8,6,8]");
        try {
            int[] rowSum = new int[]{5, 7, 10};
            int[] colSum = new int[]{8, 6, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.restoreMatrix(rowSum, colSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[0,5,0], [6,1,0], [2,0,8]]");
        System.out.println();
    }
}