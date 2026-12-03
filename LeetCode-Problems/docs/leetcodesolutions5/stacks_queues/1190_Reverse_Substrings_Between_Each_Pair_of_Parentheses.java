import util.*;

class Solution1190_Reverse_Substrings_Between_Each_Pair_of_Parentheses {
    public String reverseParentheses(String s) {
        StringBuilder stk = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == ')') {
                StringBuilder t = new StringBuilder();
                while (stk.charAt(stk.length() - 1) != '(') {
                    t.append(stk.charAt(stk.length() - 1));
                    stk.deleteCharAt(stk.length() - 1);
                }
                stk.deleteCharAt(stk.length() - 1);
                stk.append(t);
            } else {
                stk.append(c);
            }
        }
        return stk.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1190_Reverse_Substrings_Between_Each_Pair_of_Parentheses _tcSol = new Solution1190_Reverse_Substrings_Between_Each_Pair_of_Parentheses();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"(abcd)\"");
        try {
            String s = "(abcd)";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"dcba\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"(u(love)i)\"");
        try {
            String s = "(u(love)i)";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"iloveu\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"(ed(et(oc))el)\"");
        try {
            String s = "(ed(et(oc))el)";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"leetcode\"");
        System.out.println();
    }
}
