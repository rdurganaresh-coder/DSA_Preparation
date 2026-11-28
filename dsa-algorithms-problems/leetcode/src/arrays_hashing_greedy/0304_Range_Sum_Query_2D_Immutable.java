package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class NumMatrix0304 {
    private int[][] s;

    public NumMatrix0304(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        s = new int[m + 1][n + 1];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                s[i + 1][j + 1] = s[i + 1][j] + s[i][j + 1] - s[i][j] + matrix[i][j];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return s[row2 + 1][col2 + 1] - s[row2 + 1][col1] - s[row1][col2 + 1] + s[row1][col1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"NumMatrix\", \"sumRegion\", \"sumRegion\", \"sumRegion\"] [[[[3, 0, 1, 4, 2], [5, 6, 3, 2, 1], [1, 2, 0, 1, 5], [4, 1, 0, 1, 7], [1, 0, 3, 0, 5]]], [2, 1, 4, 3], [1, 1, 2, 2], [1, 2, 2, 4]]");
        try {
            NumMatrix0304 _o = new NumMatrix0304(new int[][]{new int[]{3, 0, 1, 4, 2}, new int[]{5, 6, 3, 2, 1}, new int[]{1, 2, 0, 1, 5}, new int[]{4, 1, 0, 1, 7}, new int[]{1, 0, 3, 0, 5}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.sumRegion(2, 1, 4, 3)));
            _r.add(LeetCodeUtils.show(_o.sumRegion(1, 1, 2, 2)));
            _r.add(LeetCodeUtils.show(_o.sumRegion(1, 2, 2, 4)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 8, 11, 12]");
        System.out.println();
    }
}

/**
 * Your NumMatrix0304 object will be instantiated and called as such:
 * NumMatrix0304 obj = new NumMatrix0304(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */