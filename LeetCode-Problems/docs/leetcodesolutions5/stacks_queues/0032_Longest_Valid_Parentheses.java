import util.*;

class Solution0032_Longest_Valid_Parentheses {
    public int longestValidParentheses(String s) {
        int n = s.length();
        int[] f = new int[n + 1];
        int ans = 0;
        for (int i = 2; i <= n; ++i) {
            if (s.charAt(i - 1) == ')') {
                if (s.charAt(i - 2) == '(') {
                    f[i] = f[i - 2] + 2;
                } else {
                    int j = i - f[i - 1] - 1;
                    if (j > 0 && s.charAt(j - 1) == '(') {
                        f[i] = f[i - 1] + 2 + f[j - 1];
                    }
                }
                ans = Math.max(ans, f[i]);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0032_Longest_Valid_Parentheses _tcSol = new Solution0032_Longest_Valid_Parentheses();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"(()\"");
        try {
            String s = "(()";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestValidParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \")()())\"");
        try {
            String s = ")()())";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestValidParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"\"");
        try {
            String s = "";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestValidParentheses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}