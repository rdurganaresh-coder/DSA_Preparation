package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2910_Minimum_Number_of_Groups_to_Create_a_Valid_Assignment {
    public int minGroupsForValidAssignment(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        int k = nums.length;
        for (int v : cnt.values()) {
            k = Math.min(k, v);
        }
        for (;; --k) {
            int ans = 0;
            for (int v : cnt.values()) {
                if (v / k < v % k) {
                    ans = 0;
                    break;
                }
                ans += (v + k) / (k + 1);
            }
            if (ans > 0) {
                return ans;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2910_Minimum_Number_of_Groups_to_Create_a_Valid_Assignment _tcSol = new Solution2910_Minimum_Number_of_Groups_to_Create_a_Valid_Assignment();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "balls = [3,2,3,2,3]");
        try {
            int[] nums = new int[]{3, 2, 3, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minGroupsForValidAssignment(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "balls = [10,10,10,3,1,1]");
        try {
            int[] nums = new int[]{10, 10, 10, 3, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minGroupsForValidAssignment(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}