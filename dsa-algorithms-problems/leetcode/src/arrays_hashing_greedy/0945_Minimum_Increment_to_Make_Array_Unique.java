package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0945_Minimum_Increment_to_Make_Array_Unique {
    public int minIncrementForUnique(int[] nums) {
        Arrays.sort(nums);
        int ans = 0, y = -1;
        for (int x : nums) {
            y = Math.max(y + 1, x);
            ans += y - x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0945_Minimum_Increment_to_Make_Array_Unique _tcSol = new Solution0945_Minimum_Increment_to_Make_Array_Unique();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,2]");
        try {
            int[] nums = new int[]{1, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minIncrementForUnique(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,2,1,2,1,7]");
        try {
            int[] nums = new int[]{3, 2, 1, 2, 1, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minIncrementForUnique(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}