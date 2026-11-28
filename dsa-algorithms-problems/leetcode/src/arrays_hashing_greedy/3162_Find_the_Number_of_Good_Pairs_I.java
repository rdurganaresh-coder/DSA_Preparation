package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3162_Find_the_Number_of_Good_Pairs_I {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int ans = 0;
        for (int x : nums1) {
            for (int y : nums2) {
                if (x % (y * k) == 0) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3162_Find_the_Number_of_Good_Pairs_I _tcSol = new Solution3162_Find_the_Number_of_Good_Pairs_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums1 = [1,3,4], nums2 = [1,3,4], k = 1");
        try {
            int[] nums1 = new int[]{1, 3, 4};
            int[] nums2 = new int[]{1, 3, 4};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPairs(nums1, nums2, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums1 = [1,2,4,12], nums2 = [2,4], k = 3");
        try {
            int[] nums1 = new int[]{1, 2, 4, 12};
            int[] nums2 = new int[]{2, 4};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPairs(nums1, nums2, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}