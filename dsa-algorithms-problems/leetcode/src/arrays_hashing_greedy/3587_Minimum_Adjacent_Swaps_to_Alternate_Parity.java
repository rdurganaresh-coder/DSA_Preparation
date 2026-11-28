package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution3587_Minimum_Adjacent_Swaps_to_Alternate_Parity {
    private List<Integer>[] pos = new List[2];
    private int[] nums;

    public int minSwaps(int[] nums) {
        this.nums = nums;
        Arrays.setAll(pos, k -> new ArrayList<>());
        for (int i = 0; i < nums.length; ++i) {
            pos[nums[i] & 1].add(i);
        }
        if (Math.abs(pos[0].size() - pos[1].size()) > 1) {
            return -1;
        }
        if (pos[0].size() > pos[1].size()) {
            return calc(0);
        }
        if (pos[0].size() < pos[1].size()) {
            return calc(1);
        }
        return Math.min(calc(0), calc(1));
    }

    private int calc(int k) {
        int res = 0;
        for (int i = 0; i < nums.length; i += 2) {
            res += Math.abs(pos[k].get(i / 2) - i);
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3587_Minimum_Adjacent_Swaps_to_Alternate_Parity _tcSol = new Solution3587_Minimum_Adjacent_Swaps_to_Alternate_Parity();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,4,6,5,7]");
        try {
            int[] nums = new int[]{2, 4, 6, 5, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSwaps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,4,5,7]");
        try {
            int[] nums = new int[]{2, 4, 5, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSwaps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3]");
        try {
            int[] nums = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSwaps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 4");
        System.out.println("  Input   : " + "nums = [4,5,6,8]");
        try {
            int[] nums = new int[]{4, 5, 6, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSwaps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}