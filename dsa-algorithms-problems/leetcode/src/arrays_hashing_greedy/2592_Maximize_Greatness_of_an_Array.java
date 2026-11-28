package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2592_Maximize_Greatness_of_an_Array {
    public int maximizeGreatness(int[] nums) {
        Arrays.sort(nums);
        int i = 0;
        for (int x : nums) {
            if (x > nums[i]) {
                ++i;
            }
        }
        return i;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2592_Maximize_Greatness_of_an_Array _tcSol = new Solution2592_Maximize_Greatness_of_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,5,2,1,3,1]");
        try {
            int[] nums = new int[]{1, 3, 5, 2, 1, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximizeGreatness(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4]");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximizeGreatness(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}