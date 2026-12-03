import util.*;

class Solution2781_Length_of_the_Longest_Valid_Substring {
    public int longestValidSubstring(String word, List<String> forbidden) {
        var s = new HashSet<>(forbidden);
        int ans = 0, n = word.length();
        for (int i = 0, j = 0; j < n; ++j) {
            for (int k = j; k > Math.max(j - 10, i - 1); --k) {
                if (s.contains(word.substring(k, j + 1))) {
                    i = k + 1;
                    break;
                }
            }
            ans = Math.max(ans, j - i + 1);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2781_Length_of_the_Longest_Valid_Substring _tcSol = new Solution2781_Length_of_the_Longest_Valid_Substring();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"cbaaaabc\", forbidden = [\"aaa\",\"cb\"]");
        try {
            String word = "cbaaaabc";
            List<String> forbidden = LeetCodeUtils.list("aaa", "cb");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestValidSubstring(word, forbidden)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"leetcode\", forbidden = [\"de\",\"le\",\"e\"]");
        try {
            String word = "leetcode";
            List<String> forbidden = LeetCodeUtils.list("de", "le", "e");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestValidSubstring(word, forbidden)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}