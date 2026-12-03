import util.*;

class Solution2730_Find_the_Longest_Semi_Repetitive_Substring {
    public int longestSemiRepetitiveSubstring(String s) {
        int ans = 1, n = s.length();
        for (int i = 1, j = 0, cnt = 0; i < n; ++i) {
            cnt += s.charAt(i) == s.charAt(i - 1) ? 1 : 0;
            for (; cnt > 1; ++j) {
                cnt -= s.charAt(j) == s.charAt(j + 1) ? 1 : 0;
            }
            ans = Math.max(ans, i - j + 1);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2730_Find_the_Longest_Semi_Repetitive_Substring _tcSol = new Solution2730_Find_the_Longest_Semi_Repetitive_Substring();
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