import util.*;

class Solution1614_Maximum_Nesting_Depth_of_the_Parentheses {
    public int maxDepth(String s) {
        int ans = 0, d = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == '(') {
                ans = Math.max(ans, ++d);
            } else if (c == ')') {
                --d;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1614_Maximum_Nesting_Depth_of_the_Parentheses _tcSol = new Solution1614_Maximum_Nesting_Depth_of_the_Parentheses();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"(1+(2*3)+((8)/4))+1\"");
        try {
            String s = "(1+(2*3)+((8)/4))+1";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDepth(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"(1)+((2))+(((3)))\"");
        try {
            String s = "(1)+((2))+(((3)))";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDepth(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"()(())((()()))\"");
        try {
            String s = "()(())((()()))";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDepth(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}