import util.*;

class Solution2645_Minimum_Additions_to_Make_Valid_String {
    public int addMinimum(String word) {
        String s = "abc";
        int ans = 0, n = word.length();
        for (int i = 0, j = 0; j < n; i = (i + 1) % 3) {
            if (word.charAt(j) != s.charAt(i)) {
                ++ans;
            } else {
                ++j;
            }
        }
        if (word.charAt(n - 1) != 'c') {
            ans += word.charAt(n - 1) == 'b' ? 1 : 2;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2645_Minimum_Additions_to_Make_Valid_String _tcSol = new Solution2645_Minimum_Additions_to_Make_Valid_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"b\"");
        try {
            String word = "b";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addMinimum(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"aaa\"");
        try {
            String word = "aaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addMinimum(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"abc\"");
        try {
            String word = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addMinimum(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}