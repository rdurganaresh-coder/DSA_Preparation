import util.*;

class Solution0020_Valid_Parentheses {
    public boolean isValid(String s) {
        Deque<Character> stk = new ArrayDeque<>();
        Map<Character, Character> d = new HashMap<>(3);
        d.put('(', ')');
        d.put('[', ']');
        d.put('{', '}');
        for (char c : s.toCharArray()) {
            if (d.containsKey(c)) {
                stk.push(d.get(c));
            } else if (stk.isEmpty() || stk.pop() != c) {
                return false;
            }
        }
        return stk.isEmpty();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0020_Valid_Parentheses _tcSol = new Solution0020_Valid_Parentheses();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"()\"");
        try {
            String s = "()";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"()[]{}\"");
        try {
            String s = "()[]{}";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"(]\"");
        try {
            String s = "(]";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 4");
        System.out.println("  Input   : " + "s = \"([])\"");
        try {
            String s = "([])";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 5");
        System.out.println("  Input   : " + "s = \"([)]\"");
        try {
            String s = "([)]";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
