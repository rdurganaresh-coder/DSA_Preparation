import util.*;

class Solution1464_Maximum_Product_of_Two_Elements_in_an_Array_2 {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return (nums[n - 1] - 1) * (nums[n - 2] - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1464_Maximum_Product_of_Two_Elements_in_an_Array_2 _tcSol = new Solution1464_Maximum_Product_of_Two_Elements_in_an_Array_2();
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