package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution3315_Construct_the_Minimum_Bitwise_Array_II {
    public int[] minBitwiseArray(List<Integer> nums) {
        int n = nums.size();
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            int x = nums.get(i);
            if (x == 2) {
                ans[i] = -1;
            } else {
                for (int j = 1; j < 32; ++j) {
                    if ((x >> j & 1) == 0) {
                        ans[i] = x ^ 1 << (j - 1);
                        break;
                    }
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3315_Construct_the_Minimum_Bitwise_Array_II _tcSol = new Solution3315_Construct_the_Minimum_Bitwise_Array_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,5,7]");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 3, 5, 7);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minBitwiseArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1,1,4,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [11,13,31]");
        try {
            List<Integer> nums = LeetCodeUtils.list(11, 13, 31);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minBitwiseArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[9,12,15]");
        System.out.println();
    }
}
