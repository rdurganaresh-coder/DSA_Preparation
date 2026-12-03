import util.*;

class Solution2697_Lexicographically_Smallest_Palindrome {
    public String makeSmallestPalindrome(String s) {
        char[] cs = s.toCharArray();
        for (int i = 0, j = cs.length - 1; i < j; ++i, --j) {
            cs[i] = cs[j] = (char) Math.min(cs[i], cs[j]);
        }
        return new String(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2697_Lexicographically_Smallest_Palindrome _tcSol = new Solution2697_Lexicographically_Smallest_Palindrome();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"egcfe\"");
        try {
            String s = "egcfe";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.makeSmallestPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"efcfe\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcd\"");
        try {
            String s = "abcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.makeSmallestPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abba\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"seven\"");
        try {
            String s = "seven";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.makeSmallestPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"neven\"");
        System.out.println();
    }
}