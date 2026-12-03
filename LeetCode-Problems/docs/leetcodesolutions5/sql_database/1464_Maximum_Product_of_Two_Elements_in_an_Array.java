import util.*;

class Solution1464_Maximum_Product_of_Two_Elements_in_an_Array {
    public int maxProduct(int[] nums) {
        int ans = 0;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                ans = Math.max(ans, (nums[i] - 1) * (nums[j] - 1));
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1464_Maximum_Product_of_Two_Elements_in_an_Array _tcSol = new Solution1464_Maximum_Product_of_Two_Elements_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,4,5,2]");
        try {
            int[] nums = new int[]{3, 4, 5, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,5,4,5]");
        try {
            int[] nums = new int[]{1, 5, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "16");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,7]");
        try {
            int[] nums = new int[]{3, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}