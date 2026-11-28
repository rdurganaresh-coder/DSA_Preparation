package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2905_Find_Indices_With_Index_and_Value_Difference_II {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int mi = 0;
        int mx = 0;
        for (int i = indexDifference; i < nums.length; ++i) {
            int j = i - indexDifference;
            if (nums[j] < nums[mi]) {
                mi = j;
            }
            if (nums[j] > nums[mx]) {
                mx = j;
            }
            if (nums[i] - nums[mi] >= valueDifference) {
                return new int[] {mi, i};
            }
            if (nums[mx] - nums[i] >= valueDifference) {
                return new int[] {mx, i};
            }
        }
        return new int[] {-1, -1};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2905_Find_Indices_With_Index_and_Value_Difference_II _tcSol = new Solution2905_Find_Indices_With_Index_and_Value_Difference_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,1,4,1], indexDifference = 2, valueDifference = 4");
        try {
            int[] nums = new int[]{5, 1, 4, 1};
            int indexDifference = 2;
            int valueDifference = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findIndices(nums, indexDifference, valueDifference)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,1], indexDifference = 0, valueDifference = 0");
        try {
            int[] nums = new int[]{2, 1};
            int indexDifference = 0;
            int valueDifference = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findIndices(nums, indexDifference, valueDifference)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,0]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3], indexDifference = 2, valueDifference = 4");
        try {
            int[] nums = new int[]{1, 2, 3};
            int indexDifference = 2;
            int valueDifference = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findIndices(nums, indexDifference, valueDifference)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1,-1]");
        System.out.println();
    }
}