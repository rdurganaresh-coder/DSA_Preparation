package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0439_Ternary_Expression_Parser {
    public String parseTernary(String expression) {
        Deque<Character> stk = new ArrayDeque<>();
        boolean cond = false;
        for (int i = expression.length() - 1; i >= 0; --i) {
            char c = expression.charAt(i);
            if (c == ':') {
                continue;
            }
            if (c == '?') {
                cond = true;
            } else {
                if (cond) {
                    if (c == 'T') {
                        char x = stk.pop();
                        stk.pop();
                        stk.push(x);
                    } else {
                        stk.pop();
                    }
                    cond = false;
                } else {
                    stk.push(c);
                }
            }
        }
        return String.valueOf(stk.peek());
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0439_Ternary_Expression_Parser _tcSol = new Solution0439_Ternary_Expression_Parser();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "expression = \"T?2:3\"");
        try {
            String expression = "T?2:3";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.parseTernary(expression)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"2\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "expression = \"F?1:T?4:5\"");
        try {
            String expression = "F?1:T?4:5";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.parseTernary(expression)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"4\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "expression = \"T?T?F:5:3\"");
        try {
            String expression = "T?T?F:5:3";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.parseTernary(expression)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"F\"");
        System.out.println();
    }
}