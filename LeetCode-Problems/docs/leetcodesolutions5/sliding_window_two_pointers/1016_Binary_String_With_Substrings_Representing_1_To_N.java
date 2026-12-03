import util.*;

class Solution1016_Binary_String_With_Substrings_Representing_1_To_N {
    public boolean queryString(String s, int n) {
        if (n > 1000) {
            return false;
        }
        for (int i = n; i > n / 2; i--) {
            if (!s.contains(Integer.toBinaryString(i))) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1016_Binary_String_With_Substrings_Representing_1_To_N _tcSol = new Solution1016_Binary_String_With_Substrings_Representing_1_To_N();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"0110\", n = 3");
        try {
            String s = "0110";
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.queryString(s, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"0110\", n = 4");
        try {
            String s = "0110";
            int n = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.queryString(s, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}