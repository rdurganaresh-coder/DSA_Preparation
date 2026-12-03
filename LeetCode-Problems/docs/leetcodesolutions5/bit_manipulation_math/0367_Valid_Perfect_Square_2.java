import util.*;

class Solution0367_Valid_Perfect_Square_2 {
    public boolean isPerfectSquare(int num) {
        for (int i = 1; num > 0; i += 2) {
            num -= i;
        }
        return num == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0367_Valid_Perfect_Square_2 _tcSol = new Solution0367_Valid_Perfect_Square_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 16");
        try {
            int num = 16;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPerfectSquare(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 14");
        try {
            int num = 14;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPerfectSquare(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}