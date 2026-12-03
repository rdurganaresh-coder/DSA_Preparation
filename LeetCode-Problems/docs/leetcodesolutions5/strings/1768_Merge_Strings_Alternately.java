import util.*;

class Solution1768_Merge_Strings_Alternately {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < m || i < n; ++i) {
            if (i < m) {
                ans.append(word1.charAt(i));
            }
            if (i < n) {
                ans.append(word2.charAt(i));
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1768_Merge_Strings_Alternately _tcSol = new Solution1768_Merge_Strings_Alternately();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word1 = \"abc\", word2 = \"pqr\"");
        try {
            String word1 = "abc";
            String word2 = "pqr";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mergeAlternately(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"apbqcr\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word1 = \"ab\", word2 = \"pqrs\"");
        try {
            String word1 = "ab";
            String word2 = "pqrs";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mergeAlternately(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"apbqrs\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word1 = \"abcd\", word2 = \"pq\"");
        try {
            String word1 = "abcd";
            String word2 = "pq";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mergeAlternately(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"apbqcd\"");
        System.out.println();
    }
}