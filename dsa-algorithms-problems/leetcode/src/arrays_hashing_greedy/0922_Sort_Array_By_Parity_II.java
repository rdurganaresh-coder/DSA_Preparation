package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0922_Sort_Array_By_Parity_II {
    public int[] sortArrayByParityII(int[] nums) {
        for (int i = 0, j = 1; i < nums.length; i += 2) {
            if (nums[i] % 2 == 1) {
                while (nums[j] % 2 == 1) {
                    j += 2;
                }
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }
        return nums;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0922_Sort_Array_By_Parity_II _tcSol = new Solution0922_Sort_Array_By_Parity_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,2,5,7]");
        try {
            int[] nums = new int[]{4, 2, 5, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortArrayByParityII(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,5,2,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,3]");
        try {
            int[] nums = new int[]{2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortArrayByParityII(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3]");
        System.out.println();
    }
}