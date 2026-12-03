import util.*;

class Solution3042_Count_Prefix_and_Suffix_Pairs_I {
    public int countPrefixSuffixPairs(String[] words) {
        int ans = 0;
        int n = words.length;
        for (int i = 0; i < n; ++i) {
            String s = words[i];
            for (int j = i + 1; j < n; ++j) {
                String t = words[j];
                if (t.startsWith(s) && t.endsWith(s)) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3042_Count_Prefix_and_Suffix_Pairs_I _tcSol = new Solution3042_Count_Prefix_and_Suffix_Pairs_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"a\",\"aba\",\"ababa\",\"aa\"]");
        try {
            String[] words = new String[]{"a", "aba", "ababa", "aa"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPrefixSuffixPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"pa\",\"papa\",\"ma\",\"mama\"]");
        try {
            String[] words = new String[]{"pa", "papa", "ma", "mama"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPrefixSuffixPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "words = [\"abab\",\"ab\"]");
        try {
            String[] words = new String[]{"abab", "ab"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPrefixSuffixPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}