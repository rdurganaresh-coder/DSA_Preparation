import util.*;

class Solution2430_Maximum_Deletions_on_a_String_2 {
    public int deleteString(String s) {
        int n = s.length();
        int[][] g = new int[n + 1][n + 1];
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (s.charAt(i) == s.charAt(j)) {
                    g[i][j] = g[i + 1][j + 1] + 1;
                }
            }
        }
        int[] f = new int[n];
        for (int i = n - 1; i >= 0; --i) {
            f[i] = 1;
            for (int j = 1; j <= (n - i) / 2; ++j) {
                if (g[i][i + j] >= j) {
                    f[i] = Math.max(f[i], f[i + j] + 1);
                }
            }
        }
        return f[0];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2430_Maximum_Deletions_on_a_String_2 _tcSol = new Solution2430_Maximum_Deletions_on_a_String_2();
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