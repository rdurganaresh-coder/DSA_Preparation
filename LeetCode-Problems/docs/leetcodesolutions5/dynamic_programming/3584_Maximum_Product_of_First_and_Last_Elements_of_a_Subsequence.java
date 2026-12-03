import util.*;

class Solution3584_Maximum_Product_of_First_and_Last_Elements_of_a_Subsequence {
    public long maximumProduct(int[] nums, int m) {
        long ans = Long.MIN_VALUE;
        int mx = Integer.MIN_VALUE;
        int mi = Integer.MAX_VALUE;
        for (int i = m - 1; i < nums.length; ++i) {
            int x = nums[i];
            int y = nums[i - m + 1];
            mi = Math.min(mi, y);
            mx = Math.max(mx, y);
            ans = Math.max(ans, Math.max(1L * x * mi, 1L * x * mx));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3584_Maximum_Product_of_First_and_Last_Elements_of_a_Subsequence _tcSol = new Solution3584_Maximum_Product_of_First_and_Last_Elements_of_a_Subsequence();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [-1,-9,2,3,-2,-3,1], m = 1");
        try {
            int[] nums = new int[]{-1, -9, 2, 3, -2, -3, 1};
            int m = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProduct(nums, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "81");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3,-5,5,6,-4], m = 3");
        try {
            int[] nums = new int[]{1, 3, -5, 5, 6, -4};
            int m = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProduct(nums, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2,-1,2,-6,5,2,-5,7], m = 2");
        try {
            int[] nums = new int[]{2, -1, 2, -6, 5, 2, -5, 7};
            int m = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProduct(nums, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "35");
        System.out.println();
    }
}