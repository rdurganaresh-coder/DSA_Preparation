import util.*;

class Solution2952_Minimum_Number_of_Coins_to_be_Added {
    public int minimumAddedCoins(int[] coins, int target) {
        Arrays.sort(coins);
        int ans = 0;
        for (int i = 0, s = 1; s <= target;) {
            if (i < coins.length && coins[i] <= s) {
                s += coins[i++];
            } else {
                s <<= 1;
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2952_Minimum_Number_of_Coins_to_be_Added _tcSol = new Solution2952_Minimum_Number_of_Coins_to_be_Added();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "coins = [1,4,10], target = 19");
        try {
            int[] coins = new int[]{1, 4, 10};
            int target = 19;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumAddedCoins(coins, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "coins = [1,4,10,5,7,19], target = 19");
        try {
            int[] coins = new int[]{1, 4, 10, 5, 7, 19};
            int target = 19;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumAddedCoins(coins, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "coins = [1,1,1], target = 20");
        try {
            int[] coins = new int[]{1, 1, 1};
            int target = 20;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumAddedCoins(coins, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}