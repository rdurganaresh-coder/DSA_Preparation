package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3523_Make_Array_Non_decreasing {
    public int maximumPossibleSize(int[] nums) {
        int ans = 0, mx = 0;
        for (int x : nums) {
            if (mx <= x) {
                ++ans;
                mx = x;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3523_Make_Array_Non_decreasing _tcSol = new Solution3523_Make_Array_Non_decreasing();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,2,5,3,5]");
        try {
            int[] nums = new int[]{4, 2, 5, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPossibleSize(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3]");
        try {
            int[] nums = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPossibleSize(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}