import util.*;

class Solution2186_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram_II {
    public int minSteps(String s, String t) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        for (char c : t.toCharArray()) {
            --cnt[c - 'a'];
        }
        int ans = 0;
        for (int v : cnt) {
            ans += Math.abs(v);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2186_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram_II _tcSol = new Solution2186_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"leetcode\", t = \"coats\"");
        try {
            String s = "leetcode";
            String t = "coats";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSteps(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"night\", t = \"thing\"");
        try {
            String s = "night";
            String t = "thing";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSteps(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}