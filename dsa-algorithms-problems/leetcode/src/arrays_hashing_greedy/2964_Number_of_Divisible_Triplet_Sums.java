package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2964_Number_of_Divisible_Triplet_Sums {
    public int divisibleTripletCount(int[] nums, int d) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int ans = 0, n = nums.length;
        for (int j = 0; j < n; ++j) {
            for (int k = j + 1; k < n; ++k) {
                int x = (d - (nums[j] + nums[k]) % d) % d;
                ans += cnt.getOrDefault(x, 0);
            }
            cnt.merge(nums[j] % d, 1, Integer::sum);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2964_Number_of_Divisible_Triplet_Sums _tcSol = new Solution2964_Number_of_Divisible_Triplet_Sums();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,3,4,7,8], d = 5");
        try {
            int[] nums = new int[]{3, 3, 4, 7, 8};
            int d = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.divisibleTripletCount(nums, d)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,3,3,3], d = 3");
        try {
            int[] nums = new int[]{3, 3, 3, 3};
            int d = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.divisibleTripletCount(nums, d)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,3,3,3], d = 6");
        try {
            int[] nums = new int[]{3, 3, 3, 3};
            int d = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.divisibleTripletCount(nums, d)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}