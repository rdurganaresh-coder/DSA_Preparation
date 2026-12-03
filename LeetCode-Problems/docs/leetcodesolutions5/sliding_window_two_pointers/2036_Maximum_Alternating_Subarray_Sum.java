import util.*;

class Solution2036_Maximum_Alternating_Subarray_Sum {
    public long maximumAlternatingSubarraySum(int[] nums) {
        final long inf = 1L << 60;
        long ans = -inf, f = -inf, g = -inf;
        for (int x : nums) {
            long ff = Math.max(g, 0) + x;
            g = f - x;
            f = ff;
            ans = Math.max(ans, Math.max(f, g));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2036_Maximum_Alternating_Subarray_Sum _tcSol = new Solution2036_Maximum_Alternating_Subarray_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,-1,1,2]");
        try {
            int[] nums = new int[]{3, -1, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumAlternatingSubarraySum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,2,2,2]");
        try {
            int[] nums = new int[]{2, 2, 2, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumAlternatingSubarraySum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1]");
        try {
            int[] nums = new int[]{1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumAlternatingSubarraySum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}