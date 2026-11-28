package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2980_Check_if_Bitwise_OR_Has_Trailing_Zeros {
    public boolean hasTrailingZeros(int[] nums) {
        int cnt = 0;
        for (int x : nums) {
            cnt += (x & 1 ^ 1);
        }
        return cnt >= 2;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2980_Check_if_Bitwise_OR_Has_Trailing_Zeros _tcSol = new Solution2980_Check_if_Bitwise_OR_Has_Trailing_Zeros();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,4,5]");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasTrailingZeros(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,4,8,16]");
        try {
            int[] nums = new int[]{2, 4, 8, 16};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasTrailingZeros(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,3,5,7,9]");
        try {
            int[] nums = new int[]{1, 3, 5, 7, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasTrailingZeros(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}