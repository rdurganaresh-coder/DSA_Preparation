import util.*;

class Solution2083_Substrings_That_Begin_and_End_With_the_Same_Letter {
    public long numberOfSubstrings(String s) {
        int[] cnt = new int[26];
        long ans = 0;
        for (char c : s.toCharArray()) {
            ans += ++cnt[c - 'a'];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2083_Substrings_That_Begin_and_End_With_the_Same_Letter _tcSol = new Solution2083_Substrings_That_Begin_and_End_With_the_Same_Letter();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcba\"");
        try {
            String s = "abcba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abacad\"");
        try {
            String s = "abacad";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"a\"");
        try {
            String s = "a";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
