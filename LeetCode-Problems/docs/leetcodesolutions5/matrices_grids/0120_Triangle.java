import util.*;

class Solution0120_Triangle {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] f = new int[n + 1][n + 1];
        for (int i = n - 1; i >= 0; --i) {
            for (int j = 0; j <= i; ++j) {
                f[i][j] = Math.min(f[i + 1][j], f[i + 1][j + 1]) + triangle.get(i).get(j);
            }
        }
        return f[0][0];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0120_Triangle _tcSol = new Solution0120_Triangle();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]");
        try {
            List<List<Integer>> triangle = LeetCodeUtils.list(LeetCodeUtils.list(2), LeetCodeUtils.list(3, 4), LeetCodeUtils.list(6, 5, 7), LeetCodeUtils.list(4, 1, 8, 3));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTotal(triangle)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "triangle = [[-10]]");
        try {
            List<List<Integer>> triangle = LeetCodeUtils.list(LeetCodeUtils.list(-10));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTotal(triangle)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-10");
        System.out.println();
    }
}
