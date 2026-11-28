package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1413_Minimum_Value_to_Get_Positive_Step_by_Step_Sum {
    public int minStartValue(int[] nums) {
        int s = 0;
        int t = Integer.MAX_VALUE;
        for (int num : nums) {
            s += num;
            t = Math.min(t, s);
        }
        return Math.max(1, 1 - t);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1413_Minimum_Value_to_Get_Positive_Step_by_Step_Sum _tcSol = new Solution1413_Minimum_Value_to_Get_Positive_Step_by_Step_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [-3,2,-3,4,2]");
        try {
            int[] nums = new int[]{-3, 2, -3, 4, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minStartValue(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2]");
        try {
            int[] nums = new int[]{1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minStartValue(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,-2,-3]");
        try {
            int[] nums = new int[]{1, -2, -3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minStartValue(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}