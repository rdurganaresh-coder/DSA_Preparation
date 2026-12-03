import util.*;

class Solution0392_Is_Subsequence {
    public boolean isSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        int i = 0, j = 0;
        while (i < m && j < n) {
            if (s.charAt(i) == t.charAt(j)) {
                ++i;
            }
            ++j;
        }
        return i == m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0392_Is_Subsequence _tcSol = new Solution0392_Is_Subsequence();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abc\", t = \"ahbgdc\"");
        try {
            String s = "abc";
            String t = "ahbgdc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSubsequence(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"axc\", t = \"ahbgdc\"");
        try {
            String s = "axc";
            String t = "ahbgdc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSubsequence(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}