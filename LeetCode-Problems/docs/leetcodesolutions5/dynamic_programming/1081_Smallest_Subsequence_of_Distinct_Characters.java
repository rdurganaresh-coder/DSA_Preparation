import util.*;

class Solution1081_Smallest_Subsequence_of_Distinct_Characters {
    public String smallestSubsequence(String text) {
        int[] cnt = new int[26];
        for (char c : text.toCharArray()) {
            ++cnt[c - 'a'];
        }
        boolean[] vis = new boolean[26];
        char[] cs = new char[text.length()];
        int top = -1;
        for (char c : text.toCharArray()) {
            --cnt[c - 'a'];
            if (!vis[c - 'a']) {
                while (top >= 0 && c < cs[top] && cnt[cs[top] - 'a'] > 0) {
                    vis[cs[top--] - 'a'] = false;
                }
                cs[++top] = c;
                vis[c - 'a'] = true;
            }
        }
        return String.valueOf(cs, 0, top + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1081_Smallest_Subsequence_of_Distinct_Characters _tcSol = new Solution1081_Smallest_Subsequence_of_Distinct_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"bcabc\"");
        try {
            String text = "bcabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestSubsequence(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abc\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"cbacdcbc\"");
        try {
            String text = "cbacdcbc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestSubsequence(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"acdb\"");
        System.out.println();
    }
}