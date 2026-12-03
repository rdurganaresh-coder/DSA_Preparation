import util.*;

class Solution3298_Count_Substrings_That_Can_Be_Rearranged_to_Contain_a_String_II {
    public long validSubstringCount(String word1, String word2) {
        if (word1.length() < word2.length()) {
            return 0;
        }
        int[] cnt = new int[26];
        int need = 0;
        for (int i = 0; i < word2.length(); ++i) {
            if (++cnt[word2.charAt(i) - 'a'] == 1) {
                ++need;
            }
        }
        long ans = 0;
        int[] win = new int[26];
        for (int l = 0, r = 0; r < word1.length(); ++r) {
            int c = word1.charAt(r) - 'a';
            if (++win[c] == cnt[c]) {
                --need;
            }
            while (need == 0) {
                c = word1.charAt(l) - 'a';
                if (win[c] == cnt[c]) {
                    ++need;
                }
                --win[c];
                ++l;
            }
            ans += l;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3298_Count_Substrings_That_Can_Be_Rearranged_to_Contain_a_String_II _tcSol = new Solution3298_Count_Substrings_That_Can_Be_Rearranged_to_Contain_a_String_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word1 = \"bcca\", word2 = \"abc\"");
        try {
            String word1 = "bcca";
            String word2 = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validSubstringCount(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word1 = \"abcabc\", word2 = \"abc\"");
        try {
            String word1 = "abcabc";
            String word2 = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validSubstringCount(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word1 = \"abcabc\", word2 = \"aaabc\"");
        try {
            String word1 = "abcabc";
            String word2 = "aaabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validSubstringCount(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
