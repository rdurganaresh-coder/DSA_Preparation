import util.*;

class Solution3084_Count_Substrings_Starting_and_Ending_with_Given_Character {
    public long countSubstrings(String s, char c) {
        long cnt = s.chars().filter(ch -> ch == c).count();
        return cnt + cnt * (cnt - 1) / 2;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3084_Count_Substrings_Starting_and_Ending_with_Given_Character _tcSol = new Solution3084_Count_Substrings_Starting_and_Ending_with_Given_Character();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abada\", c = \"a\"");
        try {
            String s = "abada";
            char c = 'a';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubstrings(s, c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"zzz\", c = \"z\"");
        try {
            String s = "zzz";
            char c = 'z';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubstrings(s, c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}