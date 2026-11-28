package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3375_Minimum_Operations_to_Make_Array_Values_Equal_to_K {
    public int minOperations(int[] nums, int k) {
        Set<Integer> s = new HashSet<>();
        int mi = 1 << 30;
        for (int x : nums) {
            if (x < k) {
                return -1;
            }
            mi = Math.min(mi, x);
            s.add(x);
        }
        return s.size() - (mi == k ? 1 : 0);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3375_Minimum_Operations_to_Make_Array_Values_Equal_to_K _tcSol = new Solution3375_Minimum_Operations_to_Make_Array_Values_Equal_to_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,2,5,4,5], k = 2");
        try {
            int[] nums = new int[]{5, 2, 5, 4, 5};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,1,2], k = 2");
        try {
            int[] nums = new int[]{2, 1, 2};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [9,7,5,3], k = 1");
        try {
            int[] nums = new int[]{9, 7, 5, 3};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
