package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1133_Largest_Unique_Number {
    public int largestUniqueNumber(int[] nums) {
        int[] cnt = new int[1001];
        for (int x : nums) {
            ++cnt[x];
        }
        for (int x = 1000; x >= 0; --x) {
            if (cnt[x] == 1) {
                return x;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1133_Largest_Unique_Number _tcSol = new Solution1133_Largest_Unique_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,7,3,9,4,9,8,3,1]");
        try {
            int[] nums = new int[]{5, 7, 3, 9, 4, 9, 8, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestUniqueNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [9,9,8,8]");
        try {
            int[] nums = new int[]{9, 9, 8, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestUniqueNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}