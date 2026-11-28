package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2789_Largest_Element_in_an_Array_after_Merge_Operations {
    public long maxArrayValue(int[] nums) {
        int n = nums.length;
        long ans = nums[n - 1], t = nums[n - 1];
        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] <= t) {
                t += nums[i];
            } else {
                t = nums[i];
            }
            ans = Math.max(ans, t);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2789_Largest_Element_in_an_Array_after_Merge_Operations _tcSol = new Solution2789_Largest_Element_in_an_Array_after_Merge_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,7,9,3]");
        try {
            int[] nums = new int[]{2, 3, 7, 9, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxArrayValue(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "21");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,3,3]");
        try {
            int[] nums = new int[]{5, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxArrayValue(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();
    }
}