import util.*;

class Solution0087_Scramble_String {
    private Boolean[][][] f;
    private String s1;
    private String s2;

    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        this.s1 = s1;
        this.s2 = s2;
        f = new Boolean[n][n][n + 1];
        return dfs(0, 0, n);
    }

    private boolean dfs(int i, int j, int k) {
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        if (k == 1) {
            return s1.charAt(i) == s2.charAt(j);
        }
        for (int h = 1; h < k; ++h) {
            if (dfs(i, j, h) && dfs(i + h, j + h, k - h)) {
                return f[i][j][k] = true;
            }
            if (dfs(i + h, j, k - h) && dfs(i, j + k - h, h)) {
                return f[i][j][k] = true;
            }
        }
        return f[i][j][k] = false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0087_Scramble_String _tcSol = new Solution0087_Scramble_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s1 = \"great\", s2 = \"rgeat\"");
        try {
            String s1 = "great";
            String s2 = "rgeat";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isScramble(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s1 = \"abcde\", s2 = \"caebd\"");
        try {
            String s1 = "abcde";
            String s2 = "caebd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isScramble(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s1 = \"a\", s2 = \"a\"");
        try {
            String s1 = "a";
            String s2 = "a";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isScramble(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}