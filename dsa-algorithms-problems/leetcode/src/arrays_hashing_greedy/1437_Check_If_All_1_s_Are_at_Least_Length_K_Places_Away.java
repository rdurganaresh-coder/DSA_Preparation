package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1437_Check_If_All_1_s_Are_at_Least_Length_K_Places_Away {
    public boolean kLengthApart(int[] nums, int k) {
        int j = -(k + 1);
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] == 1) {
                if (i - j - 1 < k) {
                    return false;
                }
                j = i;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1437_Check_If_All_1_s_Are_at_Least_Length_K_Places_Away _tcSol = new Solution1437_Check_If_All_1_s_Are_at_Least_Length_K_Places_Away();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,0,0,0,1,0,0,1], k = 2");
        try {
            int[] nums = new int[]{1, 0, 0, 0, 1, 0, 0, 1};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kLengthApart(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,0,0,1,0,1], k = 2");
        try {
            int[] nums = new int[]{1, 0, 0, 1, 0, 1};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kLengthApart(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}