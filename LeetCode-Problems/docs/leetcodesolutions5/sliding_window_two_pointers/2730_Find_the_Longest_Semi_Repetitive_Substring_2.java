import util.*;

class Solution2730_Find_the_Longest_Semi_Repetitive_Substring_2 {
    public int longestSemiRepetitiveSubstring(String s) {
        int n = s.length();
        int cnt = 0, l = 0;
        for (int i = 1; i < n; ++i) {
            cnt += s.charAt(i) == s.charAt(i - 1) ? 1 : 0;
            if (cnt > 1) {
                cnt -= s.charAt(l) == s.charAt(++l) ? 1 : 0;
            }
        }
        return n - l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2730_Find_the_Longest_Semi_Repetitive_Substring_2 _tcSol = new Solution2730_Find_the_Longest_Semi_Repetitive_Substring_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"52233\"");
        try {
            String s = "52233";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSemiRepetitiveSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"5494\"");
        try {
            String s = "5494";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSemiRepetitiveSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"1111111\"");
        try {
            String s = "1111111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSemiRepetitiveSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}