package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2341_Maximum_Number_of_Pairs_in_Array {
    public int[] numberOfPairs(int[] nums) {
        int[] cnt = new int[101];
        for (int x : nums) {
            ++cnt[x];
        }
        int s = 0;
        for (int v : cnt) {
            s += v / 2;
        }
        return new int[] {s, nums.length - s * 2};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2341_Maximum_Number_of_Pairs_in_Array _tcSol = new Solution2341_Maximum_Number_of_Pairs_in_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,2,1,3,2,2]");
        try {
            int[] nums = new int[]{1, 3, 2, 1, 3, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPairs(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1]");
        try {
            int[] nums = new int[]{1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPairs(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,0]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [0]");
        try {
            int[] nums = new int[]{0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPairs(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1]");
        System.out.println();
    }
}