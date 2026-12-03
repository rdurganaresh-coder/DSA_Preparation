import util.*;

class Solution0918_Maximum_Sum_Circular_Subarray {
    public int maxSubarraySumCircular(int[] nums) {
        final int inf = 1 << 30;
        int pmi = 0, pmx = -inf;
        int ans = -inf, s = 0, smi = inf;
        for (int x : nums) {
            s += x;
            ans = Math.max(ans, s - pmi);
            smi = Math.min(smi, s - pmx);
            pmi = Math.min(pmi, s);
            pmx = Math.max(pmx, s);
        }
        return Math.max(ans, s - smi);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0918_Maximum_Sum_Circular_Subarray _tcSol = new Solution0918_Maximum_Sum_Circular_Subarray();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,-2,3,-2]");
        try {
            int[] nums = new int[]{1, -2, 3, -2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSubarraySumCircular(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,-3,5]");
        try {
            int[] nums = new int[]{5, -3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSubarraySumCircular(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [-3,-2,-3]");
        try {
            int[] nums = new int[]{-3, -2, -3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSubarraySumCircular(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-2");
        System.out.println();
    }
}