import util.*;

class Solution2219_Maximum_Sum_Score_of_Array {
    public long maximumSumScore(int[] nums) {
        long l = 0, r = 0;
        for (int x : nums) {
            r += x;
        }
        long ans = Long.MIN_VALUE;
        for (int x : nums) {
            l += x;
            ans = Math.max(ans, Math.max(l, r));
            r -= x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2219_Maximum_Sum_Score_of_Array _tcSol = new Solution2219_Maximum_Sum_Score_of_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,3,-2,5]");
        try {
            int[] nums = new int[]{4, 3, -2, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSumScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-3,-5]");
        try {
            int[] nums = new int[]{-3, -5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSumScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-3");
        System.out.println();
    }
}
