package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2733_Neither_Minimum_nor_Maximum {
    public int findNonMinOrMax(int[] nums) {
        int mi = 100, mx = 0;
        for (int x : nums) {
            mi = Math.min(mi, x);
            mx = Math.max(mx, x);
        }
        for (int x : nums) {
            if (x != mi && x != mx) {
                return x;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2733_Neither_Minimum_nor_Maximum _tcSol = new Solution2733_Neither_Minimum_nor_Maximum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,2,1,4]");
        try {
            int[] nums = new int[]{3, 2, 1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findNonMinOrMax(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2]");
        try {
            int[] nums = new int[]{1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findNonMinOrMax(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2,1,3]");
        try {
            int[] nums = new int[]{2, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findNonMinOrMax(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}