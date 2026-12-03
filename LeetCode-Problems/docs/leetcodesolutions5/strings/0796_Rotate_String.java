import util.*;

class Solution0796_Rotate_String {
    public boolean rotateString(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0796_Rotate_String _tcSol = new Solution0796_Rotate_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcde\", goal = \"cdeab\"");
        try {
            String s = "abcde";
            String goal = "cdeab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rotateString(s, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcde\", goal = \"abced\"");
        try {
            String s = "abcde";
            String goal = "abced";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rotateString(s, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}