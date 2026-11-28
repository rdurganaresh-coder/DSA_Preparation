package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0645_Set_Mismatch {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int s1 = (1 + n) * n / 2;
        int s2 = 0;
        Set<Integer> set = new HashSet<>();
        int s = 0;
        for (int x : nums) {
            if (set.add(x)) {
                s2 += x;
            }
            s += x;
        }
        return new int[] {s - s2, s1 - s2};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0645_Set_Mismatch _tcSol = new Solution0645_Set_Mismatch();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,2,4]");
        try {
            int[] nums = new int[]{1, 2, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findErrorNums(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1]");
        try {
            int[] nums = new int[]{1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findErrorNums(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2]");
        System.out.println();
    }
}