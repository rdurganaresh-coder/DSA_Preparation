import util.*;

class Solution2311_Longest_Binary_Subsequence_Less_Than_or_Equal_to_K {
    public int longestSubsequence(String s, int k) {
        int ans = 0, v = 0;
        for (int i = s.length() - 1; i >= 0; --i) {
            if (s.charAt(i) == '0') {
                ++ans;
            } else if (ans < 30 && (v | 1 << ans) <= k) {
                v |= 1 << ans;
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2311_Longest_Binary_Subsequence_Less_Than_or_Equal_to_K _tcSol = new Solution2311_Longest_Binary_Subsequence_Less_Than_or_Equal_to_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1001010\", k = 5");
        try {
            String s = "1001010";
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubsequence(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"00101001\", k = 1");
        try {
            String s = "00101001";
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubsequence(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}