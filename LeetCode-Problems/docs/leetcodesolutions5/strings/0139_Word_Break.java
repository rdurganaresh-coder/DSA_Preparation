import util.*;

class Solution0139_Word_Break {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] f = new boolean[n + 1];
        f[0] = true;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (f[j] && words.contains(s.substring(j, i))) {
                    f[i] = true;
                    break;
                }
            }
        }
        return f[n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0139_Word_Break _tcSol = new Solution0139_Word_Break();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"leetcode\", wordDict = [\"leet\",\"code\"]");
        try {
            String s = "leetcode";
            List<String> wordDict = LeetCodeUtils.list("leet", "code");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.wordBreak(s, wordDict)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"applepenapple\", wordDict = [\"apple\",\"pen\"]");
        try {
            String s = "applepenapple";
            List<String> wordDict = LeetCodeUtils.list("apple", "pen");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.wordBreak(s, wordDict)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"catsandog\", wordDict = [\"cats\",\"dog\",\"sand\",\"and\",\"cat\"]");
        try {
            String s = "catsandog";
            List<String> wordDict = LeetCodeUtils.list("cats", "dog", "sand", "and", "cat");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.wordBreak(s, wordDict)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}