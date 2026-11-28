package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0324_Wiggle_Sort_II {
    public void wiggleSort(int[] nums) {
        int[] arr = nums.clone();
        Arrays.sort(arr);
        int n = nums.length;
        int i = (n - 1) >> 1, j = n - 1;
        for (int k = 0; k < n; ++k) {
            if (k % 2 == 0) {
                nums[k] = arr[i--];
            } else {
                nums[k] = arr[j--];
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0324_Wiggle_Sort_II _tcSol = new Solution0324_Wiggle_Sort_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,5,1,1,6,4]");
        try {
            int[] nums = new int[]{1, 5, 1, 1, 6, 4};
            _tcSol.wiggleSort(nums);
            System.out.println("  Output  : " + LeetCodeUtils.show(nums));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,6,1,5,1,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3,2,2,3,1]");
        try {
            int[] nums = new int[]{1, 3, 2, 2, 3, 1};
            _tcSol.wiggleSort(nums);
            System.out.println("  Output  : " + LeetCodeUtils.show(nums));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3,1,3,1,2]");
        System.out.println();
    }
}