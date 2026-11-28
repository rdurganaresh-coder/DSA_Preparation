package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2154_Keep_Multiplying_Found_Values_by_Two {

    public int findFinalValue(int[] nums, int original) {
        Set<Integer> s = new HashSet<>();
        for (int num : nums) {
            s.add(num);
        }
        while (s.contains(original)) {
            original <<= 1;
        }
        return original;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2154_Keep_Multiplying_Found_Values_by_Two _tcSol = new Solution2154_Keep_Multiplying_Found_Values_by_Two();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,3,6,1,12], original = 3");
        try {
            int[] nums = new int[]{5, 3, 6, 1, 12};
            int original = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findFinalValue(nums, original)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "24");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,7,9], original = 4");
        try {
            int[] nums = new int[]{2, 7, 9};
            int original = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findFinalValue(nums, original)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}