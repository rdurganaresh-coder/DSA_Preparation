package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2974_Minimum_Number_Game_2 {
    public int[] numberGame(int[] nums) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i += 2) {
            int t = nums[i];
            nums[i] = nums[i + 1];
            nums[i + 1] = t;
        }
        return nums;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2974_Minimum_Number_Game_2 _tcSol = new Solution2974_Minimum_Number_Game_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,4,2,3]");
        try {
            int[] nums = new int[]{5, 4, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberGame(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,5,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,5]");
        try {
            int[] nums = new int[]{2, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberGame(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,2]");
        System.out.println();
    }
}