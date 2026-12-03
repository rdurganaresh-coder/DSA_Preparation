import util.*;

class Solution0344_Reverse_String {
    public void reverseString(char[] s) {
        for (int i = 0, j = s.length - 1; i < j; ++i, --j) {
            char t = s[i];
            s[i] = s[j];
            s[j] = t;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0344_Reverse_String _tcSol = new Solution0344_Reverse_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = [\"h\",\"e\",\"l\",\"l\",\"o\"]");
        try {
            char[] s = new char[]{'h', 'e', 'l', 'l', 'o'};
            _tcSol.reverseString(s);
            System.out.println("  Output  : " + LeetCodeUtils.show(s));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"o\",\"l\",\"l\",\"e\",\"h\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = [\"H\",\"a\",\"n\",\"n\",\"a\",\"h\"]");
        try {
            char[] s = new char[]{'H', 'a', 'n', 'n', 'a', 'h'};
            _tcSol.reverseString(s);
            System.out.println("  Output  : " + LeetCodeUtils.show(s));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"h\",\"a\",\"n\",\"n\",\"a\",\"H\"]");
        System.out.println();
    }
}