package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3048_Earliest_Second_to_Mark_Indices_I {
    private int[] nums;
    private int[] changeIndices;

    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        this.nums = nums;
        this.changeIndices = changeIndices;
        int m = changeIndices.length;
        int l = 1, r = m + 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l > m ? -1 : l;
    }

    private boolean check(int t) {
        int[] last = new int[nums.length + 1];
        for (int s = 0; s < t; ++s) {
            last[changeIndices[s]] = s;
        }
        int decrement = 0;
        int marked = 0;
        for (int s = 0; s < t; ++s) {
            int i = changeIndices[s];
            if (last[i] == s) {
                if (decrement < nums[i - 1]) {
                    return false;
                }
                decrement -= nums[i - 1];
                ++marked;
            } else {
                ++decrement;
            }
        }
        return marked == nums.length;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3048_Earliest_Second_to_Mark_Indices_I _tcSol = new Solution3048_Earliest_Second_to_Mark_Indices_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,2,0], changeIndices = [2,2,2,2,3,2,2,1]");
        try {
            int[] nums = new int[]{2, 2, 0};
            int[] changeIndices = new int[]{2, 2, 2, 2, 3, 2, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.earliestSecondToMarkIndices(nums, changeIndices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3], changeIndices = [1,1,1,2,1,1,1]");
        try {
            int[] nums = new int[]{1, 3};
            int[] changeIndices = new int[]{1, 1, 1, 2, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.earliestSecondToMarkIndices(nums, changeIndices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [0,1], changeIndices = [2,2,2]");
        try {
            int[] nums = new int[]{0, 1};
            int[] changeIndices = new int[]{2, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.earliestSecondToMarkIndices(nums, changeIndices)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}