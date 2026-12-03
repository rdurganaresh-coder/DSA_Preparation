import util.*;

class Solution0680_Valid_Palindrome_II {
    private char[] s;

    public boolean validPalindrome(String S) {
        this.s = S.toCharArray();
        for (int i = 0, j = s.length - 1; i < j; ++i, --j) {
            if (s[i] != s[j]) {
                return check(i + 1, j) || check(i, j - 1);
            }
        }
        return true;
    }

    private boolean check(int i, int j) {
        for (; i < j; ++i, --j) {
            if (s[i] != s[j]) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0680_Valid_Palindrome_II _tcSol = new Solution0680_Valid_Palindrome_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aba\"");
        try {
            String S = "aba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validPalindrome(S)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abca\"");
        try {
            String S = "abca";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validPalindrome(S)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"abc\"");
        try {
            String S = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validPalindrome(S)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
