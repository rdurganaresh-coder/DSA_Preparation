package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2006_Count_Number_of_Pairs_With_Absolute_Difference_K_2 {
    public int countKDifference(int[] nums, int k) {
        int ans = 0;
        int[] cnt = new int[110];
        for (int num : nums) {
            if (num >= k) {
                ans += cnt[num - k];
            }
            if (num + k <= 100) {
                ans += cnt[num + k];
            }
            ++cnt[num];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2006_Count_Number_of_Pairs_With_Absolute_Difference_K_2 _tcSol = new Solution2006_Count_Number_of_Pairs_With_Absolute_Difference_K_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,2,1], k = 1");
        try {
            int[] nums = new int[]{1, 2, 2, 1};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countKDifference(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3], k = 3");
        try {
            int[] nums = new int[]{1, 3};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countKDifference(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,2,1,5,4], k = 2");
        try {
            int[] nums = new int[]{3, 2, 1, 5, 4};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countKDifference(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}