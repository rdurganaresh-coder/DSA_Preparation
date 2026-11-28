package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3046_Split_the_Array {
    public boolean isPossibleToSplit(int[] nums) {
        int[] cnt = new int[101];
        for (int x : nums) {
            if (++cnt[x] >= 3) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3046_Split_the_Array _tcSol = new Solution3046_Split_the_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,1,2,2,3,4]");
        try {
            int[] nums = new int[]{1, 1, 2, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossibleToSplit(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,1,1]");
        try {
            int[] nums = new int[]{1, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossibleToSplit(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}