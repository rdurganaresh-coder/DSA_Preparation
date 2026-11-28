package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2210_Count_Hills_and_Valleys_in_an_Array {
    public int countHillValley(int[] nums) {
        int ans = 0, j = 0;
        for (int i = 1; i < nums.length - 1; ++i) {
            if (nums[i] == nums[i + 1]) {
                continue;
            }
            if (nums[i] > nums[j] && nums[i] > nums[i + 1]) {
                ++ans;
            }
            if (nums[i] < nums[j] && nums[i] < nums[i + 1]) {
                ++ans;
            }
            j = i;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2210_Count_Hills_and_Valleys_in_an_Array _tcSol = new Solution2210_Count_Hills_and_Valleys_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,4,1,1,6,5]");
        try {
            int[] nums = new int[]{2, 4, 1, 1, 6, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countHillValley(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [6,6,5,5,4,1]");
        try {
            int[] nums = new int[]{6, 6, 5, 5, 4, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countHillValley(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}