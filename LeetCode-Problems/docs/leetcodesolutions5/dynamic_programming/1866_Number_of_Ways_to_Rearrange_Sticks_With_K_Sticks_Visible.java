import util.*;

class Solution1866_Number_of_Ways_to_Rearrange_Sticks_With_K_Sticks_Visible {
    public int rearrangeSticks(int n, int k) {
        final int mod = (int) 1e9 + 7;
        int[][] f = new int[n + 1][k + 1];
        f[0][0] = 1;
        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j <= k; ++j) {
                f[i][j] = (int) ((f[i - 1][j - 1] + f[i - 1][j] * (long) (i - 1)) % mod);
            }
        }
        return f[n][k];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1866_Number_of_Ways_to_Rearrange_Sticks_With_K_Sticks_Visible _tcSol = new Solution1866_Number_of_Ways_to_Rearrange_Sticks_With_K_Sticks_Visible();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3, k = 2");
        try {
            int n = 3;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rearrangeSticks(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 5, k = 5");
        try {
            int n = 5;
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rearrangeSticks(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 20, k = 11");
        try {
            int n = 20;
            int k = 11;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rearrangeSticks(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "647427950");
        System.out.println();
    }
}