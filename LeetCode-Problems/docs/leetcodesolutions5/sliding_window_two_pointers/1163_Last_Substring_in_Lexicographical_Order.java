import util.*;

class Solution1163_Last_Substring_in_Lexicographical_Order {
    public String lastSubstring(String s) {
        int n = s.length();
        int i = 0;
        for (int j = 1, k = 0; j + k < n;) {
            int d = s.charAt(i + k) - s.charAt(j + k);
            if (d == 0) {
                ++k;
            } else if (d < 0) {
                i += k + 1;
                k = 0;
                if (i >= j) {
                    j = i + 1;
                }
            } else {
                j += k + 1;
                k = 0;
            }
        }
        return s.substring(i);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1163_Last_Substring_in_Lexicographical_Order _tcSol = new Solution1163_Last_Substring_in_Lexicographical_Order();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abab\"");
        try {
            String s = "abab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lastSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"bab\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"leetcode\"");
        try {
            String s = "leetcode";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lastSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"tcode\"");
        System.out.println();
    }
}