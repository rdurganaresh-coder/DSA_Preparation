package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.Collections;
import java.util.List;

class Solution2790_Maximum_Number_of_Groups_With_Increasing_Length {
    public int maxIncreasingGroups(List<Integer> usageLimits) {
        Collections.sort(usageLimits);
        int k = 0;
        long s = 0;
        for (int x : usageLimits) {
            s += x;
            if (s > k) {
                ++k;
                s -= k;
            }
        }
        return k;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2790_Maximum_Number_of_Groups_With_Increasing_Length _tcSol = new Solution2790_Maximum_Number_of_Groups_With_Increasing_Length();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "usageLimits = [1,2,5]");
        try {
            List<Integer> usageLimits = LeetCodeUtils.list(1, 2, 5);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxIncreasingGroups(usageLimits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "usageLimits = [2,1,2]");
        try {
            List<Integer> usageLimits = LeetCodeUtils.list(2, 1, 2);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxIncreasingGroups(usageLimits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "usageLimits = [1,1]");
        try {
            List<Integer> usageLimits = LeetCodeUtils.list(1, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxIncreasingGroups(usageLimits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}