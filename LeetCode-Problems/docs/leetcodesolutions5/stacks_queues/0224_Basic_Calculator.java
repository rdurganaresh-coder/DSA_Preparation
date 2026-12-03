import util.*;

class Solution0224_Basic_Calculator {
    public int calculate(String s) {
        Deque<Integer> stk = new ArrayDeque<>();
        int sign = 1;
        int ans = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int j = i;
                int x = 0;
                while (j < n && Character.isDigit(s.charAt(j))) {
                    x = x * 10 + s.charAt(j) - '0';
                    j++;
                }
                ans += sign * x;
                i = j - 1;
            } else if (c == '+') {
                sign = 1;
            } else if (c == '-') {
                sign = -1;
            } else if (c == '(') {
                stk.push(ans);
                stk.push(sign);
                ans = 0;
                sign = 1;
            } else if (c == ')') {
                ans = stk.pop() * ans + stk.pop();
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0224_Basic_Calculator _tcSol = new Solution0224_Basic_Calculator();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1 + 1\"");
        try {
            String s = "1 + 1";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculate(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \" 2-1 + 2 \"");
        try {
            String s = " 2-1 + 2 ";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculate(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"(1+(4+5+2)-3)+(6+8)\"");
        try {
            String s = "(1+(4+5+2)-3)+(6+8)";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculate(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "23");
        System.out.println();
    }
}