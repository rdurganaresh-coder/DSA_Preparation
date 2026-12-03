import util.*;

class Solution1040_Moving_Stones_Until_Consecutive_II {
    public int[] numMovesStonesII(int[] stones) {
        Arrays.sort(stones);
        int n = stones.length;
        int mi = n;
        int mx = Math.max(stones[n - 1] - stones[1] + 1, stones[n - 2] - stones[0] + 1) - (n - 1);
        for (int i = 0, j = 0; j < n; ++j) {
            while (stones[j] - stones[i] + 1 > n) {
                ++i;
            }
            if (j - i + 1 == n - 1 && stones[j] - stones[i] == n - 2) {
                mi = Math.min(mi, 2);
            } else {
                mi = Math.min(mi, n - (j - i + 1));
            }
        }
        return new int[] {mi, mx};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1040_Moving_Stones_Until_Consecutive_II _tcSol = new Solution1040_Moving_Stones_Until_Consecutive_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "stones = [7,4,9]");
        try {
            int[] stones = new int[]{7, 4, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numMovesStonesII(stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "stones = [6,5,4,3,10]");
        try {
            int[] stones = new int[]{6, 5, 4, 3, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numMovesStonesII(stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3]");
        System.out.println();
    }
}