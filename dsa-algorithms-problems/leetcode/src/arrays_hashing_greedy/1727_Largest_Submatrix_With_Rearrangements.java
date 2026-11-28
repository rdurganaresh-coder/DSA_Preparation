package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1727_Largest_Submatrix_With_Rearrangements {
    public int largestSubmatrix(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        for (int i = 1; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (matrix[i][j] == 1) {
                    matrix[i][j] = matrix[i - 1][j] + 1;
                }
            }
        }
        int ans = 0;
        for (var row : matrix) {
            Arrays.sort(row);
            for (int j = n - 1, k = 1; j >= 0 && row[j] > 0; --j, ++k) {
                int s = row[j] * k;
                ans = Math.max(ans, s);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1727_Largest_Submatrix_With_Rearrangements _tcSol = new Solution1727_Largest_Submatrix_With_Rearrangements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "matrix = [[0,0,1],[1,1,1],[1,0,1]]");
        try {
            int[][] matrix = new int[][]{new int[]{0, 0, 1}, new int[]{1, 1, 1}, new int[]{1, 0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestSubmatrix(matrix)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "matrix = [[1,0,1,0,1]]");
        try {
            int[][] matrix = new int[][]{new int[]{1, 0, 1, 0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestSubmatrix(matrix)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "matrix = [[1,1,0],[1,0,1]]");
        try {
            int[][] matrix = new int[][]{new int[]{1, 1, 0}, new int[]{1, 0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestSubmatrix(matrix)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}