package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0169_Majority_Element {
    public int majorityElement(int[] nums) {
        int cnt = 0, m = 0;
        for (int x : nums) {
            if (cnt == 0) {
                m = x;
                cnt = 1;
            } else {
                cnt += m == x ? 1 : -1;
            }
        }
        return m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0169_Majority_Element _tcSol = new Solution0169_Majority_Element();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,2,3]");
        try {
            int[] nums = new int[]{3, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.majorityElement(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,1,1,1,2,2]");
        try {
            int[] nums = new int[]{2, 2, 1, 1, 1, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.majorityElement(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}