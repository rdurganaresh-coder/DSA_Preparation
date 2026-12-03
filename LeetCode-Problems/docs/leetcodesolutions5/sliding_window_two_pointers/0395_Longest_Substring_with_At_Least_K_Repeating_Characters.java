import util.*;

class Solution0395_Longest_Substring_with_At_Least_K_Repeating_Characters {
    private String s;
    private int k;

    public int longestSubstring(String s, int k) {
        this.s = s;
        this.k = k;
        return dfs(0, s.length() - 1);
    }

    private int dfs(int l, int r) {
        int[] cnt = new int[26];
        for (int i = l; i <= r; ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        char split = 0;
        for (int i = 0; i < 26; ++i) {
            if (cnt[i] > 0 && cnt[i] < k) {
                split = (char) (i + 'a');
                break;
            }
        }
        if (split == 0) {
            return r - l + 1;
        }
        int i = l;
        int ans = 0;
        while (i <= r) {
            while (i <= r && s.charAt(i) == split) {
                ++i;
            }
            if (i > r) {
                break;
            }
            int j = i;
            while (j <= r && s.charAt(j) != split) {
                ++j;
            }
            int t = dfs(i, j - 1);
            ans = Math.max(ans, t);
            i = j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0395_Longest_Substring_with_At_Least_K_Repeating_Characters _tcSol = new Solution0395_Longest_Substring_with_At_Least_K_Repeating_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aaabb\", k = 3");
        try {
            String s = "aaabb";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubstring(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"ababbc\", k = 2");
        try {
            String s = "ababbc";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubstring(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}