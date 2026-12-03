import util.*;

class Solution0643_Maximum_Average_Subarray_I {
    public double findMaxAverage(int[] nums, int k) {
        int s = 0;
        for (int i = 0; i < k; ++i) {
            s += nums[i];
        }
        int ans = s;
        for (int i = k; i < nums.length; ++i) {
            s += (nums[i] - nums[i - k]);
            ans = Math.max(ans, s);
        }
        return ans * 1.0 / k;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0643_Maximum_Average_Subarray_I _tcSol = new Solution0643_Maximum_Average_Subarray_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,12,-5,-6,50,3], k = 4");
        try {
            int[] nums = new int[]{1, 12, -5, -6, 50, 3};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxAverage(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12.75000");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5], k = 1");
        try {
            int[] nums = new int[]{5};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxAverage(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5.00000");
        System.out.println();
    }
}