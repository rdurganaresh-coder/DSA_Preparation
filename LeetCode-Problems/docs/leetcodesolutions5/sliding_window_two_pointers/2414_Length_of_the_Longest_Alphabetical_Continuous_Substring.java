import util.*;

class Solution2414_Length_of_the_Longest_Alphabetical_Continuous_Substring {
    public int longestContinuousSubstring(String s) {
        int ans = 1, cnt = 1;
        for (int i = 1; i < s.length(); ++i) {
            if (s.charAt(i) - s.charAt(i - 1) == 1) {
                ans = Math.max(ans, ++cnt);
            } else {
                cnt = 1;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2414_Length_of_the_Longest_Alphabetical_Continuous_Substring _tcSol = new Solution2414_Length_of_the_Longest_Alphabetical_Continuous_Substring();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abacaba\"");
        try {
            String s = "abacaba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestContinuousSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcde\"");
        try {
            String s = "abcde";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestContinuousSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}
