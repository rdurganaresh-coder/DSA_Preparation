package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution2855_Minimum_Right_Shifts_to_Sort_the_Array {
    public int minimumRightShifts(List<Integer> nums) {
        int n = nums.size();
        int i = 1;
        while (i < n && nums.get(i - 1) < nums.get(i)) {
            ++i;
        }
        int k = i + 1;
        while (k < n && nums.get(k - 1) < nums.get(k) && nums.get(k) < nums.get(0)) {
            ++k;
        }
        return k < n ? -1 : n - i;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2855_Minimum_Right_Shifts_to_Sort_the_Array _tcSol = new Solution2855_Minimum_Right_Shifts_to_Sort_the_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,4,5,1,2]");
        try {
            List<Integer> nums = LeetCodeUtils.list(3, 4, 5, 1, 2);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumRightShifts(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3,5]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 3, 5);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumRightShifts(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2,1,4]");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 1, 4);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumRightShifts(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}