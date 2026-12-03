import util.*;

class Solution1358_Number_of_Substrings_Containing_All_Three_Characters {
    public int numberOfSubstrings(String s) {
        int[] d = new int[] {-1, -1, -1};
        int ans = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            d[c - 'a'] = i;
            ans += Math.min(d[0], Math.min(d[1], d[2])) + 1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1358_Number_of_Substrings_Containing_All_Three_Characters _tcSol = new Solution1358_Number_of_Substrings_Containing_All_Three_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcabc\"");
        try {
            String s = "abcabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aaacb\"");
        try {
            String s = "aaacb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"abc\"");
        try {
            String s = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}