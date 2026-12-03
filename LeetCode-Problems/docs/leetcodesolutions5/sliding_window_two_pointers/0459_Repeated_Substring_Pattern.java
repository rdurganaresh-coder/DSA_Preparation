import util.*;

class Solution0459_Repeated_Substring_Pattern {
    public boolean repeatedSubstringPattern(String s) {
        String str = s + s;
        return str.substring(1, str.length() - 1).contains(s);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0459_Repeated_Substring_Pattern _tcSol = new Solution0459_Repeated_Substring_Pattern();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abab\"");
        try {
            String s = "abab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedSubstringPattern(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aba\"");
        try {
            String s = "aba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedSubstringPattern(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"abcabcabcabc\"");
        try {
            String s = "abcabcabcabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedSubstringPattern(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}