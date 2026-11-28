package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

class Solution2200_Find_All_K_Distant_Indices_in_an_Array_3 {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0, j = 0; i < n; ++i) {
            while (j < i - k || (j < n && nums[j] != key)) {
                ++j;
            }
            if (j < n && j <= i + k) {
                ans.add(i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2200_Find_All_K_Distant_Indices_in_an_Array_3 _tcSol = new Solution2200_Find_All_K_Distant_Indices_in_an_Array_3();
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