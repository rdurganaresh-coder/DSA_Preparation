package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2367_Number_of_Arithmetic_Triplets_2 {
    public int arithmeticTriplets(int[] nums, int diff) {
        boolean[] vis = new boolean[301];
        for (int x : nums) {
            vis[x] = true;
        }
        int ans = 0;
        for (int x : nums) {
            if (vis[x + diff] && vis[x + diff + diff]) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2367_Number_of_Arithmetic_Triplets_2 _tcSol = new Solution2367_Number_of_Arithmetic_Triplets_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,4,6,7,10], diff = 3");
        try {
            int[] nums = new int[]{0, 1, 4, 6, 7, 10};
            int diff = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.arithmeticTriplets(nums, diff)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,5,6,7,8,9], diff = 2");
        try {
            int[] nums = new int[]{4, 5, 6, 7, 8, 9};
            int diff = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.arithmeticTriplets(nums, diff)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}