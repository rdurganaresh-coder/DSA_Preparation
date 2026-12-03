import util.*;

class Solution1561_Maximum_Number_of_Coins_You_Can_Get {
    public int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int ans = 0;
        for (int i = piles.length / 3; i < piles.length; i += 2) {
            ans += piles[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1561_Maximum_Number_of_Coins_You_Can_Get _tcSol = new Solution1561_Maximum_Number_of_Coins_You_Can_Get();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "piles = [2,4,1,2,7,8]");
        try {
            int[] piles = new int[]{2, 4, 1, 2, 7, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxCoins(piles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "piles = [2,4,5]");
        try {
            int[] piles = new int[]{2, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxCoins(piles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "piles = [9,8,7,6,5,1,2,3,4]");
        try {
            int[] piles = new int[]{9, 8, 7, 6, 5, 1, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxCoins(piles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "18");
        System.out.println();
    }
}
