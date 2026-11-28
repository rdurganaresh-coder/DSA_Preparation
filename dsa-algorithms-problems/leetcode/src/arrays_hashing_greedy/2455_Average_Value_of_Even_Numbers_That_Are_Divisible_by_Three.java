package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2455_Average_Value_of_Even_Numbers_That_Are_Divisible_by_Three {
    public int averageValue(int[] nums) {
        int s = 0, n = 0;
        for (int x : nums) {
            if (x % 6 == 0) {
                s += x;
                ++n;
            }
        }
        return n == 0 ? 0 : s / n;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2455_Average_Value_of_Even_Numbers_That_Are_Divisible_by_Three _tcSol = new Solution2455_Average_Value_of_Even_Numbers_That_Are_Divisible_by_Three();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,6,10,12,15]");
        try {
            int[] nums = new int[]{1, 3, 6, 10, 12, 15};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.averageValue(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,4,7,10]");
        try {
            int[] nums = new int[]{1, 2, 4, 7, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.averageValue(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}