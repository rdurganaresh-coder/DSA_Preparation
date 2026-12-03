import util.*;

class Solution1913_Maximum_Product_Difference_Between_Two_Pairs {
    public int maxProductDifference(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return nums[n - 1] * nums[n - 2] - nums[0] * nums[1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1913_Maximum_Product_Difference_Between_Two_Pairs _tcSol = new Solution1913_Maximum_Product_Difference_Between_Two_Pairs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,6,2,7,4]");
        try {
            int[] nums = new int[]{5, 6, 2, 7, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProductDifference(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "34");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,2,5,9,7,4,8]");
        try {
            int[] nums = new int[]{4, 2, 5, 9, 7, 4, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProductDifference(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "64");
        System.out.println();
    }
}