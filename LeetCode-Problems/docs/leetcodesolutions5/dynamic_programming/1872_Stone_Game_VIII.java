import util.*;

class Solution1872_Stone_Game_VIII {
    private Integer[] f;
    private int[] s;
    private int n;

    public int stoneGameVIII(int[] stones) {
        n = stones.length;
        f = new Integer[n];
        for (int i = 1; i < n; ++i) {
            stones[i] += stones[i - 1];
        }
        s = stones;
        return dfs(1);
    }

    private int dfs(int i) {
        if (i >= n - 1) {
            return s[i];
        }
        if (f[i] == null) {
            f[i] = Math.max(dfs(i + 1), s[i] - dfs(i + 1));
        }
        return f[i];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1872_Stone_Game_VIII _tcSol = new Solution1872_Stone_Game_VIII();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "stones = [-1,2,-3,4,-5]");
        try {
            int[] stones = new int[]{-1, 2, -3, 4, -5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stoneGameVIII(stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "stones = [7,-6,5,10,5,-2,-6]");
        try {
            int[] stones = new int[]{7, -6, 5, 10, 5, -2, -6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stoneGameVIII(stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "stones = [-10,-12]");
        try {
            int[] stones = new int[]{-10, -12};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stoneGameVIII(stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-22");
        System.out.println();
    }
}
