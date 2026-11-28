package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution2869_Minimum_Operations_to_Collect_Elements {
    public int minOperations(List<Integer> nums, int k) {
        boolean[] isAdded = new boolean[k];
        int n = nums.size();
        int count = 0;
        for (int i = n - 1;; i--) {
            if (nums.get(i) > k || isAdded[nums.get(i) - 1]) {
                continue;
            }
            isAdded[nums.get(i) - 1] = true;
            count++;
            if (count == k) {
                return n - i;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2869_Minimum_Operations_to_Collect_Elements _tcSol = new Solution2869_Minimum_Operations_to_Collect_Elements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,1,5,4,2], k = 2");
        try {
            List<Integer> nums = LeetCodeUtils.list(3, 1, 5, 4, 2);
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,1,5,4,2], k = 5");
        try {
            List<Integer> nums = LeetCodeUtils.list(3, 1, 5, 4, 2);
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,2,5,3,1], k = 3");
        try {
            List<Integer> nums = LeetCodeUtils.list(3, 2, 5, 3, 1);
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}