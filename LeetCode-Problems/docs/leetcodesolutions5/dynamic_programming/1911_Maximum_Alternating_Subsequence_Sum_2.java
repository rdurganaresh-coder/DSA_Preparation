import util.*;

class Solution1911_Maximum_Alternating_Subsequence_Sum_2 {
    public long maxAlternatingSum(int[] nums) {
        long f = 0, g = 0;
        for (int x : nums) {
            long ff = Math.max(g - x, f);
            long gg = Math.max(f + x, g);
            f = ff;
            g = gg;
        }
        return Math.max(f, g);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1911_Maximum_Alternating_Subsequence_Sum_2 _tcSol = new Solution1911_Maximum_Alternating_Subsequence_Sum_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,2,5,3]");
        try {
            int[] nums = new int[]{4, 2, 5, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxAlternatingSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,6,7,8]");
        try {
            int[] nums = new int[]{5, 6, 7, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxAlternatingSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [6,2,1,2,4,5]");
        try {
            int[] nums = new int[]{6, 2, 1, 2, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxAlternatingSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}