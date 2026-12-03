import util.*;

class Solution1021_Remove_Outermost_Parentheses {
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        int cnt = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == '(') {
                if (++cnt > 1) {
                    ans.append(c);
                }
            } else {
                if (--cnt > 0) {
                    ans.append(c);
                }
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1021_Remove_Outermost_Parentheses _tcSol = new Solution1021_Remove_Outermost_Parentheses();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"(()())(())\"");
        try {
            String s = "(()())(())";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOuterParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"()()()\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"(()())(())(()(()))\"");
        try {
            String s = "(()())(())(()(()))";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOuterParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"()()()()(())\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"()()\"");
        try {
            String s = "()()";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOuterParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}