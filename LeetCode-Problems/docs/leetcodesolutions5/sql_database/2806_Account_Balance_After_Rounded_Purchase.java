import util.*;

class Solution2806_Account_Balance_After_Rounded_Purchase {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int diff = 100, x = 0;
        for (int y = 100; y >= 0; y -= 10) {
            int t = Math.abs(y - purchaseAmount);
            if (t < diff) {
                diff = t;
                x = y;
            }
        }
        return 100 - x;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2806_Account_Balance_After_Rounded_Purchase _tcSol = new Solution2806_Account_Balance_After_Rounded_Purchase();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "purchaseAmount = 9");
        try {
            int purchaseAmount = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.accountBalanceAfterPurchase(purchaseAmount)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "90");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "purchaseAmount = 15");
        try {
            int purchaseAmount = 15;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.accountBalanceAfterPurchase(purchaseAmount)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "80");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "purchaseAmount = 10");
        try {
            int purchaseAmount = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.accountBalanceAfterPurchase(purchaseAmount)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "90");
        System.out.println();
    }
}