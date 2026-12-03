import util.*;

class Solution1798_Maximum_Number_of_Consecutive_Values_You_Can_Make {
    public int getMaximumConsecutive(int[] coins) {
        Arrays.sort(coins);
        int ans = 1;
        for (int v : coins) {
            if (v > ans) {
                break;
            }
            ans += v;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1798_Maximum_Number_of_Consecutive_Values_You_Can_Make _tcSol = new Solution1798_Maximum_Number_of_Consecutive_Values_You_Can_Make();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "coins = [1,3]");
        try {
            int[] coins = new int[]{1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaximumConsecutive(coins)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "coins = [1,1,1,4]");
        try {
            int[] coins = new int[]{1, 1, 1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaximumConsecutive(coins)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "coins = [1,4,10,3,1]");
        try {
            int[] coins = new int[]{1, 4, 10, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaximumConsecutive(coins)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();
    }
}