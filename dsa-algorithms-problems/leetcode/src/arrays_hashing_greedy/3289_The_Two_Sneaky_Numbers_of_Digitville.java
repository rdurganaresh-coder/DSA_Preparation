package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3289_The_Two_Sneaky_Numbers_of_Digitville {
    public int[] getSneakyNumbers(int[] nums) {
        int[] ans = new int[2];
        int[] cnt = new int[100];
        int k = 0;
        for (int x : nums) {
            if (++cnt[x] == 2) {
                ans[k++] = x;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3289_The_Two_Sneaky_Numbers_of_Digitville _tcSol = new Solution3289_The_Two_Sneaky_Numbers_of_Digitville();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,1,0]");
        try {
            int[] nums = new int[]{0, 1, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getSneakyNumbers(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,3,2,1,3,2]");
        try {
            int[] nums = new int[]{0, 3, 2, 1, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getSneakyNumbers(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [7,1,5,4,3,4,6,0,9,5,8,2]");
        try {
            int[] nums = new int[]{7, 1, 5, 4, 3, 4, 6, 0, 9, 5, 8, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getSneakyNumbers(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,5]");
        System.out.println();
    }
}
