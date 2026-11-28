package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1121_Divide_Array_Into_Increasing_Sequences_2 {
    public boolean canDivideIntoSubsequences(int[] nums, int k) {
        int cnt = 0;
        int a = 0;
        for (int b : nums) {
            cnt = a == b ? cnt + 1 : 1;
            if (cnt * k > nums.length) {
                return false;
            }
            a = b;
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1121_Divide_Array_Into_Increasing_Sequences_2 _tcSol = new Solution1121_Divide_Array_Into_Increasing_Sequences_2();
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