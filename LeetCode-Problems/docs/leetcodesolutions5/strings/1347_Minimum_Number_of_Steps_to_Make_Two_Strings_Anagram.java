import util.*;

class Solution1347_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram {
    public int minSteps(String s, String t) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }
        int ans = 0;
        for (char c : t.toCharArray()) {
            if (--cnt[c - 'a'] < 0) {
                ans++;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1347_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram _tcSol = new Solution1347_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"bab\", t = \"aba\"");
        try {
            String s = "bab";
            String t = "aba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSteps(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"leetcode\", t = \"practice\"");
        try {
            String s = "leetcode";
            String t = "practice";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSteps(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"anagram\", t = \"mangaar\"");
        try {
            String s = "anagram";
            String t = "mangaar";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSteps(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
