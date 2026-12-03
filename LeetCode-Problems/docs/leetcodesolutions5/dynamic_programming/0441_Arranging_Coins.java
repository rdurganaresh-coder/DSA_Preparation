import util.*;

class Solution0441_Arranging_Coins {
    public int arrangeCoins(int n) {
        return (int) (Math.sqrt(2) * Math.sqrt(n + 0.125) - 0.5);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0441_Arranging_Coins _tcSol = new Solution0441_Arranging_Coins();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 5");
        try {
            int n = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.arrangeCoins(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 8");
        try {
            int n = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.arrangeCoins(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}