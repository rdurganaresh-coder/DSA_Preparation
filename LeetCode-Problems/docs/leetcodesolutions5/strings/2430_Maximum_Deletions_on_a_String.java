import util.*;

class Solution2430_Maximum_Deletions_on_a_String {
    private int n;
    private Integer[] f;
    private int[][] g;

    public int deleteString(String s) {
        n = s.length();
        f = new Integer[n];
        g = new int[n + 1][n + 1];
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (s.charAt(i) == s.charAt(j)) {
                    g[i][j] = g[i + 1][j + 1] + 1;
                }
            }
        }
        return dfs(0);
    }

    private int dfs(int i) {
        if (i == n) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        f[i] = 1;
        for (int j = 1; j <= (n - i) / 2; ++j) {
            if (g[i][i + j] >= j) {
                f[i] = Math.max(f[i], 1 + dfs(i + j));
            }
        }
        return f[i];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2430_Maximum_Deletions_on_a_String _tcSol = new Solution2430_Maximum_Deletions_on_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcabcdabc\"");
        try {
            String s = "abcabcdabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aaabaab\"");
        try {
            String s = "aaabaab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"aaaaa\"");
        try {
            String s = "aaaaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}