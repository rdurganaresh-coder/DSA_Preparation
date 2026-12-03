import util.*;

class Solution0521_Longest_Uncommon_Subsequence_I {
    public int findLUSlength(String a, String b) {
        return a.equals(b) ? -1 : Math.max(a.length(), b.length());
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0521_Longest_Uncommon_Subsequence_I _tcSol = new Solution0521_Longest_Uncommon_Subsequence_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "a = \"aba\", b = \"cdc\"");
        try {
            String a = "aba";
            String b = "cdc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLUSlength(a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "a = \"aaa\", b = \"bbb\"");
        try {
            String a = "aaa";
            String b = "bbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLUSlength(a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "a = \"aaa\", b = \"aaa\"");
        try {
            String a = "aaa";
            String b = "aaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLUSlength(a, b)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}