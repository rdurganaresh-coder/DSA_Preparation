import util.*;

class Solution1216_Valid_Palindrome_III {
    public boolean isValidPalindrome(String s, int k) {
        int n = s.length();
        int[][] f = new int[n][n];
        for (int i = 0; i < n; ++i) {
            f[i][i] = 1;
        }
        for (int i = n - 2; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (s.charAt(i) == s.charAt(j)) {
                    f[i][j] = f[i + 1][j - 1] + 2;
                } else {
                    f[i][j] = Math.max(f[i + 1][j], f[i][j - 1]);
                }
                if (f[i][j] + k >= n) {
                    return true;
                }
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1216_Valid_Palindrome_III _tcSol = new Solution1216_Valid_Palindrome_III();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcdeca\", k = 2");
        try {
            String s = "abcdeca";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValidPalindrome(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abbababa\", k = 1");
        try {
            String s = "abbababa";
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValidPalindrome(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}