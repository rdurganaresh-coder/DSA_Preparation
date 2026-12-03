import util.*;

class Solution1933_Check_if_String_Is_Decomposable_Into_Value_Equal_Substrings {
    public boolean isDecomposable(String s) {
        int i = 0, n = s.length();
        int cnt2 = 0;
        while (i < n) {
            int j = i;
            while (j < n && s.charAt(j) == s.charAt(i)) {
                ++j;
            }
            if ((j - i) % 3 == 1) {
                return false;
            }
            if ((j - i) % 3 == 2 && ++cnt2 > 1) {
                return false;
            }
            i = j;
        }
        return cnt2 == 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1933_Check_if_String_Is_Decomposable_Into_Value_Equal_Substrings _tcSol = new Solution1933_Check_if_String_Is_Decomposable_Into_Value_Equal_Substrings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"000111000\"");
        try {
            String s = "000111000";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isDecomposable(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"00011111222\"");
        try {
            String s = "00011111222";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isDecomposable(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"011100022233\"");
        try {
            String s = "011100022233";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isDecomposable(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}