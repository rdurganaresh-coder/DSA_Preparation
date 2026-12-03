import util.*;

class Solution0877_Stone_Game {
    private int[] piles;
    private int[][] f;

    public boolean stoneGame(int[] piles) {
        this.piles = piles;
        int n = piles.length;
        f = new int[n][n];
        return dfs(0, n - 1) > 0;
    }

    private int dfs(int i, int j) {
        if (i > j) {
            return 0;
        }
        if (f[i][j] != 0) {
            return f[i][j];
        }
        return f[i][j] = Math.max(piles[i] - dfs(i + 1, j), piles[j] - dfs(i, j - 1));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0877_Stone_Game _tcSol = new Solution0877_Stone_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "piles = [5,3,4,5]");
        try {
            int[] piles = new int[]{5, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stoneGame(piles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "piles = [3,7,2,3]");
        try {
            int[] piles = new int[]{3, 7, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stoneGame(piles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}