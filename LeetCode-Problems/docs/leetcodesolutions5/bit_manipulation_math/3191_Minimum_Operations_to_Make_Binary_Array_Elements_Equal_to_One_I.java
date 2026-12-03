import util.*;

class Solution3191_Minimum_Operations_to_Make_Binary_Array_Elements_Equal_to_One_I {
    public int minOperations(int[] nums) {
        int ans = 0;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            if (nums[i] == 0) {
                if (i + 2 >= n) {
                    return -1;
                }
                nums[i + 1] ^= 1;
                nums[i + 2] ^= 1;
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3191_Minimum_Operations_to_Make_Binary_Array_Elements_Equal_to_One_I _tcSol = new Solution3191_Minimum_Operations_to_Make_Binary_Array_Elements_Equal_to_One_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,1,1,0,0]");
        try {
            int[] nums = new int[]{0, 1, 1, 1, 0, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,1,1,1]");
        try {
            int[] nums = new int[]{0, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}