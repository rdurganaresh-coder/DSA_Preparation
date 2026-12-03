import util.*;

class Solution3110_Score_of_a_String {
    public int scoreOfString(String s) {
        int ans = 0;
        for (int i = 1; i < s.length(); ++i) {
            ans += Math.abs(s.charAt(i - 1) - s.charAt(i));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3110_Score_of_a_String _tcSol = new Solution3110_Score_of_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"hello\"");
        try {
            String s = "hello";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.scoreOfString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"zaz\"");
        try {
            String s = "zaz";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.scoreOfString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "50");
        System.out.println();
    }
}