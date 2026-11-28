package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2176_Count_Equal_and_Divisible_Pairs_in_an_Array {
    public int countPairs(int[] nums, int k) {
        int ans = 0;
        for (int j = 1; j < nums.length; ++j) {
            for (int i = 0; i < j; ++i) {
                ans += nums[i] == nums[j] && (i * j % k) == 0 ? 1 : 0;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2176_Count_Equal_and_Divisible_Pairs_in_an_Array _tcSol = new Solution2176_Count_Equal_and_Divisible_Pairs_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,1,2,2,2,1,3], k = 2");
        try {
            int[] nums = new int[]{3, 1, 2, 2, 2, 1, 3};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPairs(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4], k = 1");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPairs(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
