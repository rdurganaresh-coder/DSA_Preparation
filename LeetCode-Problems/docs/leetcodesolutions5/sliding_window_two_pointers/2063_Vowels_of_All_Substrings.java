import util.*;

class Solution2063_Vowels_of_All_Substrings {
    public long countVowels(String word) {
        long ans = 0;
        for (int i = 0, n = word.length(); i < n; ++i) {
            char c = word.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                ans += (i + 1L) * (n - i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2063_Vowels_of_All_Substrings _tcSol = new Solution2063_Vowels_of_All_Substrings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"aba\"");
        try {
            String word = "aba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVowels(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"abc\"");
        try {
            String word = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVowels(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"ltcd\"");
        try {
            String word = "ltcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVowels(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}