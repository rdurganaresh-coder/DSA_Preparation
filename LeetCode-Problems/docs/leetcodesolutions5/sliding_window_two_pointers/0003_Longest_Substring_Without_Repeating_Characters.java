import util.*;

class Solution0003_Longest_Substring_Without_Repeating_Characters {
    public int lengthOfLongestSubstring(String s) {
        int[] cnt = new int[128];
        int ans = 0, n = s.length();
        for (int l = 0, r = 0; r < n; ++r) {
            char c = s.charAt(r);
            ++cnt[c];
            while (cnt[c] > 1) {
                --cnt[s.charAt(l++)];
            }
            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0003_Longest_Substring_Without_Repeating_Characters _tcSol = new Solution0003_Longest_Substring_Without_Repeating_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcabcbb\"");
        try {
            String s = "abcabcbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lengthOfLongestSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"bbbbb\"");
        try {
            String s = "bbbbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lengthOfLongestSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"pwwkew\"");
        try {
            String s = "pwwkew";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lengthOfLongestSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
