import util.*;

class Solution3100_Water_Bottles_II {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int ans = numBottles;
        while (numBottles >= numExchange) {
            numBottles -= numExchange;
            ++numExchange;
            ++ans;
            ++numBottles;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3100_Water_Bottles_II _tcSol = new Solution3100_Water_Bottles_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "numBottles = 13, numExchange = 6");
        try {
            int numBottles = 13;
            int numExchange = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxBottlesDrunk(numBottles, numExchange)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "numBottles = 10, numExchange = 3");
        try {
            int numBottles = 10;
            int numExchange = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxBottlesDrunk(numBottles, numExchange)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();
    }
}