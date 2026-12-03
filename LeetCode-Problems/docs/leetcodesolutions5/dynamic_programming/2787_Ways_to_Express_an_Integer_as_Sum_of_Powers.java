import util.*;

class Solution2787_Ways_to_Express_an_Integer_as_Sum_of_Powers {
    public int numberOfWays(int n, int x) {
        final int mod = (int) 1e9 + 7;
        int[][] f = new int[n + 1][n + 1];
        f[0][0] = 1;
        for (int i = 1; i <= n; ++i) {
            long k = (long) Math.pow(i, x);
            for (int j = 0; j <= n; ++j) {
                f[i][j] = f[i - 1][j];
                if (k <= j) {
                    f[i][j] = (f[i][j] + f[i - 1][j - (int) k]) % mod;
                }
            }
        }
        return f[n][n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2787_Ways_to_Express_an_Integer_as_Sum_of_Powers _tcSol = new Solution2787_Ways_to_Express_an_Integer_as_Sum_of_Powers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 10, x = 2");
        try {
            int n = 10;
            int x = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWays(n, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4, x = 1");
        try {
            int n = 4;
            int x = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWays(n, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}