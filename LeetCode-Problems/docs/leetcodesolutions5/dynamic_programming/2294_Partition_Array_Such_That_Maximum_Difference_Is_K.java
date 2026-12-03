import util.*;

class Solution2294_Partition_Array_Such_That_Maximum_Difference_Is_K {
    public int partitionArray(int[] nums, int k) {
        Arrays.sort(nums);
        int ans = 1, a = nums[0];
        for (int b : nums) {
            if (b - a > k) {
                a = b;
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2294_Partition_Array_Such_That_Maximum_Difference_Is_K _tcSol = new Solution2294_Partition_Array_Such_That_Maximum_Difference_Is_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,6,1,2,5], k = 2");
        try {
            int[] nums = new int[]{3, 6, 1, 2, 5};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.partitionArray(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3], k = 1");
        try {
            int[] nums = new int[]{1, 2, 3};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.partitionArray(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2,2,4,5], k = 0");
        try {
            int[] nums = new int[]{2, 2, 4, 5};
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.partitionArray(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}