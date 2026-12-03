import util.*;

class Solution0326_Power_of_Three {
    public boolean isPowerOfThree(int n) {
        while (n > 2) {
            if (n % 3 != 0) {
                return false;
            }
            n /= 3;
        }
        return n == 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0326_Power_of_Three _tcSol = new Solution0326_Power_of_Three();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 27");
        try {
            int n = 27;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPowerOfThree(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 0");
        try {
            int n = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPowerOfThree(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = -1");
        try {
            int n = -1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPowerOfThree(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}