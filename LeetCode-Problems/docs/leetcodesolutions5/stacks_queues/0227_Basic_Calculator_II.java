import util.*;

class Solution0227_Basic_Calculator_II {
    public int calculate(String s) {
        Deque<Integer> stk = new ArrayDeque<>();
        char sign = '+';
        int v = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                v = v * 10 + (c - '0');
            }
            if (i == s.length() - 1 || c == '+' || c == '-' || c == '*' || c == '/') {
                if (sign == '+') {
                    stk.push(v);
                } else if (sign == '-') {
                    stk.push(-v);
                } else if (sign == '*') {
                    stk.push(stk.pop() * v);
                } else {
                    stk.push(stk.pop() / v);
                }
                sign = c;
                v = 0;
            }
        }
        int ans = 0;
        while (!stk.isEmpty()) {
            ans += stk.pop();
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0227_Basic_Calculator_II _tcSol = new Solution0227_Basic_Calculator_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"3+2*2\"");
        try {
            String s = "3+2*2";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculate(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \" 3/2 \"");
        try {
            String s = " 3/2 ";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculate(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \" 3+5 / 2 \"");
        try {
            String s = " 3+5 / 2 ";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculate(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}