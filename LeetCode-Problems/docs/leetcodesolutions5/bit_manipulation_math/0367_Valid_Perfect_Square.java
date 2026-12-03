import util.*;

class Solution0367_Valid_Perfect_Square {
    public boolean isPerfectSquare(int num) {
        int l = 1, r = num;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (1L * mid * mid >= num) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l * l == num;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0367_Valid_Perfect_Square _tcSol = new Solution0367_Valid_Perfect_Square();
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