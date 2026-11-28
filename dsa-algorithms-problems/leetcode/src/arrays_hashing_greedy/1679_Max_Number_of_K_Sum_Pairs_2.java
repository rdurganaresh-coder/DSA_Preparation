package arrays_hashing_greedy;

import util.LeetCodeUtils;

import util.LeetCodeUtils;

import java.util.HashMap;
import java.util.Map;


class Solution1679_Max_Number_of_K_Sum_Pairs_2 {
    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int ans = 0;
        for (int x : nums) {
            if (cnt.containsKey(k - x)) {
                ++ans;
                if (cnt.merge(k - x, -1, Integer::sum) == 0) {
                    cnt.remove(k - x);
                }
            } else {
                cnt.merge(x, 1, Integer::sum);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1679_Max_Number_of_K_Sum_Pairs_2 _tcSol = new Solution1679_Max_Number_of_K_Sum_Pairs_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,4], k = 5");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,1,3,4,3], k = 6");
        try {
            int[] nums = new int[]{3, 1, 3, 4, 3};
            int k = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}