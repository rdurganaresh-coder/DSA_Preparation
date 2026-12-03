import util.*;

class Solution2743_Count_Substrings_Without_Repeating_Character {
    public int numberOfSpecialSubstrings(String s) {
        int n = s.length();
        int ans = 0;
        int[] cnt = new int[26];
        for (int i = 0, j = 0; i < n; ++i) {
            int k = s.charAt(i) - 'a';
            ++cnt[k];
            while (cnt[k] > 1) {
                --cnt[s.charAt(j++) - 'a'];
            }
            ans += i - j + 1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2743_Count_Substrings_Without_Repeating_Character _tcSol = new Solution2743_Count_Substrings_Without_Repeating_Character();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcd\"");
        try {
            String s = "abcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSpecialSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"ooo\"");
        try {
            String s = "ooo";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSpecialSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"abab\"");
        try {
            String s = "abab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSpecialSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}