import util.*;

class Solution2207_Maximize_Number_of_Subsequences_in_a_String {
    public long maximumSubsequenceCount(String text, String pattern) {
        long ans = 0;
        int x = 0, y = 0;
        for (int i = 0; i < text.length(); ++i) {
            if (text.charAt(i) == pattern.charAt(1)) {
                ++y;
                ans += x;
            }
            if (text.charAt(i) == pattern.charAt(0)) {
                ++x;
            }
        }
        ans += Math.max(x, y);
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2207_Maximize_Number_of_Subsequences_in_a_String _tcSol = new Solution2207_Maximize_Number_of_Subsequences_in_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "text = \"abdcdbc\", pattern = \"ac\"");
        try {
            String text = "abdcdbc";
            String pattern = "ac";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSubsequenceCount(text, pattern)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "text = \"aabb\", pattern = \"ab\"");
        try {
            String text = "aabb";
            String pattern = "ab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSubsequenceCount(text, pattern)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}
