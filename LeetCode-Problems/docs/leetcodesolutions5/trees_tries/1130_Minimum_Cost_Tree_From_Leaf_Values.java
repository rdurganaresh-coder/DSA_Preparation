import util.*;

class Solution1130_Minimum_Cost_Tree_From_Leaf_Values {
    private Integer[][] f;
    private int[][] g;

    public int mctFromLeafValues(int[] arr) {
        int n = arr.length;
        f = new Integer[n][n];
        g = new int[n][n];
        for (int i = n - 1; i >= 0; --i) {
            g[i][i] = arr[i];
            for (int j = i + 1; j < n; ++j) {
                g[i][j] = Math.max(g[i][j - 1], arr[j]);
            }
        }
        return dfs(0, n - 1);
    }

    private int dfs(int i, int j) {
        if (i == j) {
            return 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = 1 << 30;
        for (int k = i; k < j; k++) {
            ans = Math.min(ans, dfs(i, k) + dfs(k + 1, j) + g[i][k] * g[k + 1][j]);
        }
        return f[i][j] = ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1130_Minimum_Cost_Tree_From_Leaf_Values _tcSol = new Solution1130_Minimum_Cost_Tree_From_Leaf_Values();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [6,2,4]");
        try {
            int[] arr = new int[]{6, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mctFromLeafValues(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "32");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [4,11]");
        try {
            int[] arr = new int[]{4, 11};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mctFromLeafValues(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "44");
        System.out.println();
    }
}