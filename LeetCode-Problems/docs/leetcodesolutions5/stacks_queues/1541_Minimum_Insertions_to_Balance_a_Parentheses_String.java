import util.*;

class Solution1541_Minimum_Insertions_to_Balance_a_Parentheses_String {
    public int minInsertions(String s) {
        int ans = 0, x = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '(') {
                ++x;
            } else {
                if (i < n - 1 && s.charAt(i + 1) == ')') {
                    ++i;
                } else {
                    ++ans;
                }
                if (x == 0) {
                    ++ans;
                } else {
                    --x;
                }
            }
        }
        ans += x << 1;
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1541_Minimum_Insertions_to_Balance_a_Parentheses_String _tcSol = new Solution1541_Minimum_Insertions_to_Balance_a_Parentheses_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"(()))\"");
        try {
            String s = "(()))";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minInsertions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"())\"");
        try {
            String s = "())";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minInsertions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"))())(\"");
        try {
            String s = "))())(";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minInsertions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}