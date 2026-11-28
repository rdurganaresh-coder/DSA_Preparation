package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0961_N_Repeated_Element_in_Size_2N_Array_2 {
    public int repeatedNTimes(int[] nums) {
        for (int i = 2; i < nums.length; ++i) {
            if (nums[i] == nums[i - 1] || nums[i] == nums[i - 2]) {
                return nums[i];
            }
        }
        return nums[0];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0961_N_Repeated_Element_in_Size_2N_Array_2 _tcSol = new Solution0961_N_Repeated_Element_in_Size_2N_Array_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,3]");
        try {
            int[] nums = new int[]{1, 2, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedNTimes(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,1,2,5,3,2]");
        try {
            int[] nums = new int[]{2, 1, 2, 5, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedNTimes(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [5,1,5,2,5,3,5,4]");
        try {
            int[] nums = new int[]{5, 1, 5, 2, 5, 3, 5, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedNTimes(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}
