package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;

import java.util.Arrays;


class Solution1679_Max_Number_of_K_Sum_Pairs {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0, r = nums.length - 1;
        int ans = 0;
        while (l < r) {
            int s = nums[l] + nums[r];
            if (s == k) {
                ++ans;
                ++l;
                --r;
            } else if (s > k) {
                --r;
            } else {
                ++l;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1679_Max_Number_of_K_Sum_Pairs _tcSol = new Solution1679_Max_Number_of_K_Sum_Pairs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,4], k = 5");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,1,3,4,3], k = 6");
        try {
            int[] nums = new int[]{3, 1, 3, 4, 3};
            int k = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}