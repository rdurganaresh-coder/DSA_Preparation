import util.*;

class Solution1930_Unique_Length_3_Palindromic_Subsequences {
    public int countPalindromicSubsequence(String s) {
        int ans = 0;
        for (char c = 'a'; c <= 'z'; ++c) {
            int l = s.indexOf(c), r = s.lastIndexOf(c);
            int mask = 0;
            for (int i = l + 1; i < r; ++i) {
                int j = s.charAt(i) - 'a';
                if ((mask >> j & 1) == 0) {
                    mask |= 1 << j;
                    ++ans;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1930_Unique_Length_3_Palindromic_Subsequences _tcSol = new Solution1930_Unique_Length_3_Palindromic_Subsequences();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aabca\"");
        try {
            String s = "aabca";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPalindromicSubsequence(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"adc\"");
        try {
            String s = "adc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPalindromicSubsequence(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"bbcbaba\"");
        try {
            String s = "bbcbaba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPalindromicSubsequence(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
