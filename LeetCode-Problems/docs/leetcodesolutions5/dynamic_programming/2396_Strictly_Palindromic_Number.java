import util.*;

class Solution2396_Strictly_Palindromic_Number {
    public boolean isStrictlyPalindromic(int n) {
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2396_Strictly_Palindromic_Number _tcSol = new Solution2396_Strictly_Palindromic_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 9");
        try {
            int n = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isStrictlyPalindromic(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4");
        try {
            int n = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isStrictlyPalindromic(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}