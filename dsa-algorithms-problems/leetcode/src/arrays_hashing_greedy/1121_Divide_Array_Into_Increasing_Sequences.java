package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1121_Divide_Array_Into_Increasing_Sequences {
    public boolean canDivideIntoSubsequences(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, cnt.merge(x, 1, Integer::sum));
        }
        return mx * k <= nums.length;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1121_Divide_Array_Into_Increasing_Sequences _tcSol = new Solution1121_Divide_Array_Into_Increasing_Sequences();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,2,3,3,4,4], k = 3");
        try {
            int[] nums = new int[]{1, 2, 2, 3, 3, 4, 4};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canDivideIntoSubsequences(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,6,6,7,8], k = 3");
        try {
            int[] nums = new int[]{5, 6, 6, 7, 8};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canDivideIntoSubsequences(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}