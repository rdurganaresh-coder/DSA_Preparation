import util.*;

class Solution2696_Minimum_String_Length_After_Removing_Substrings {
    public int minLength(String s) {
        Deque<Character> stk = new ArrayDeque<>();
        stk.push(' ');
        for (char c : s.toCharArray()) {
            if ((c == 'B' && stk.peek() == 'A') || (c == 'D' && stk.peek() == 'C')) {
                stk.pop();
            } else {
                stk.push(c);
            }
        }
        return stk.size() - 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2696_Minimum_String_Length_After_Removing_Substrings _tcSol = new Solution2696_Minimum_String_Length_After_Removing_Substrings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"ABFCACDB\"");
        try {
            String s = "ABFCACDB";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"ACBBD\"");
        try {
            String s = "ACBBD";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}