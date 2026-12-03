import util.*;

class Solution2161_Partition_Array_According_to_Given_Pivot {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        int[] ans = new int[n];
        int k = 0;
        for (int x : nums) {
            if (x < pivot) {
                ans[k++] = x;
            }
        }
        for (int x : nums) {
            if (x == pivot) {
                ans[k++] = x;
            }
        }
        for (int x : nums) {
            if (x > pivot) {
                ans[k++] = x;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2161_Partition_Array_According_to_Given_Pivot _tcSol = new Solution2161_Partition_Array_According_to_Given_Pivot();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [9,12,5,10,14,3,10], pivot = 10");
        try {
            int[] nums = new int[]{9, 12, 5, 10, 14, 3, 10};
            int pivot = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pivotArray(nums, pivot)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[9,5,3,10,10,12,14]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-3,4,3,2], pivot = 2");
        try {
            int[] nums = new int[]{-3, 4, 3, 2};
            int pivot = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pivotArray(nums, pivot)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-3,2,4,3]");
        System.out.println();
    }
}