import util.*;

class Solution1456_Maximum_Number_of_Vowels_in_a_Substring_of_Given_Length {
    public int maxVowels(String s, int k) {
        int cnt = 0;
        for (int i = 0; i < k; ++i) {
            if (isVowel(s.charAt(i))) {
                ++cnt;
            }
        }
        int ans = cnt;
        for (int i = k; i < s.length(); ++i) {
            if (isVowel(s.charAt(i))) {
                ++cnt;
            }
            if (isVowel(s.charAt(i - k))) {
                --cnt;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1456_Maximum_Number_of_Vowels_in_a_Substring_of_Given_Length _tcSol = new Solution1456_Maximum_Number_of_Vowels_in_a_Substring_of_Given_Length();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abciiidef\", k = 3");
        try {
            String s = "abciiidef";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxVowels(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aeiou\", k = 2");
        try {
            String s = "aeiou";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxVowels(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"leetcode\", k = 3");
        try {
            String s = "leetcode";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxVowels(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}