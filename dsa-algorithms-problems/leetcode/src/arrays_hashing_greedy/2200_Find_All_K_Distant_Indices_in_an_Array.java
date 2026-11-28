package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

class Solution2200_Find_All_K_Distant_Indices_in_an_Array {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (Math.abs(i - j) <= k && nums[j] == key) {
                    ans.add(i);
                    break;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2200_Find_All_K_Distant_Indices_in_an_Array _tcSol = new Solution2200_Find_All_K_Distant_Indices_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,4,9,1,3,9,5], key = 9, k = 1");
        try {
            int[] nums = new int[]{3, 4, 9, 1, 3, 9, 5};
            int key = 9;
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findKDistantIndices(nums, key, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4,5,6]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,2,2,2], key = 2, k = 2");
        try {
            int[] nums = new int[]{2, 2, 2, 2, 2};
            int key = 2;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findKDistantIndices(nums, key, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,2,3,4]");
        System.out.println();
    }
}