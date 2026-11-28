package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;

import java.util.List;

/**
 * // This is the BinaryMatrix's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface BinaryMatrix {
 *     public int get(int row, int col) {}
 *     public List<Integer> dimensions {}
 * };
 */

// 1. Fixed BinaryMatrix interface (added missing parentheses on dimensions())
interface BinaryMatrix {
    public int get(int row, int col);
    public List<Integer> dimensions();
}

// 2. Concrete BinaryMatrix implementation for local testing
class BinaryMatrixImpl implements BinaryMatrix {
    private final int[][] matrix;
    private int callCount = 0;

    public BinaryMatrixImpl(int[][] matrix) {
        this.matrix = matrix;
    }

    @Override
    public int get(int row, int col) {
        callCount++;
        return matrix[row][col];
    }

    @Override
    public List<Integer> dimensions() {
        return List.of(matrix.length, matrix.length > 0 ? matrix[0].length : 0);
    }

    public int getCallCount() {
        return callCount;
    }
}

class Solution1428_Leftmost_Column_with_at_Least_a_One {
    public int leftMostColumnWithOne(BinaryMatrix binaryMatrix) {
        List<Integer> e = binaryMatrix.dimensions();
        int m = e.get(0), n = e.get(1);
        int ans = n;
        for (int i = 0; i < m; ++i) {
            int l = 0, r = n;
            while (l < r) {
                int mid = (l + r) >> 1;
                if (binaryMatrix.get(i, mid) == 1) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            ans = Math.min(ans, l);
        }
        return ans >= n ? -1 : ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int leftMostColumnWithOne(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1428_Leftmost_Column_with_at_Least_a_One (unsupported types (int leftMostColumnWithOne(...)))");
        try {
            Solution1428_Leftmost_Column_with_at_Least_a_One _tcSol = new Solution1428_Leftmost_Column_with_at_Least_a_One();
            Object _res = _tcSol.leftMostColumnWithOne(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}