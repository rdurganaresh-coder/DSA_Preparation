package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution2897_Apply_Operations_on_Array_to_Maximize_Sum_of_Squares {
    public int maxSum(List<Integer> nums, int k) {
        final int mod = (int) 1e9 + 7;
        int[] cnt = new int[31];
        for (int x : nums) {
            for (int i = 0; i < 31; ++i) {
                if ((x >> i & 1) == 1) {
                    ++cnt[i];
                }
            }
        }
        long ans = 0;
        while (k-- > 0) {
            int x = 0;
            for (int i = 0; i < 31; ++i) {
                if (cnt[i] > 0) {
                    x |= 1 << i;
                    --cnt[i];
                }
            }
            ans = (ans + 1L * x * x) % mod;
        }
        return (int) ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2897_Apply_Operations_on_Array_to_Maximize_Sum_of_Squares _tcSol = new Solution2897_Apply_Operations_on_Array_to_Maximize_Sum_of_Squares();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,6,5,8], k = 2");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 6, 5, 8);
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSum(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "261");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,5,4,7], k = 3");
        try {
            List<Integer> nums = LeetCodeUtils.list(4, 5, 4, 7);
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSum(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "90");
        System.out.println();
    }
}