import util.*;

class Solution0921_Minimum_Add_to_Make_Parentheses_Valid_2 {
    public int minAddToMakeValid(String s) {
        int ans = 0, cnt = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                ++cnt;
            } else if (cnt > 0) {
                --cnt;
            } else {
                ++ans;
            }
        }
        ans += cnt;
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0921_Minimum_Add_to_Make_Parentheses_Valid_2 _tcSol = new Solution0921_Minimum_Add_to_Make_Parentheses_Valid_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"())\"");
        try {
            String s = "())";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minAddToMakeValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"(((\"");
        try {
            String s = "(((";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minAddToMakeValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}