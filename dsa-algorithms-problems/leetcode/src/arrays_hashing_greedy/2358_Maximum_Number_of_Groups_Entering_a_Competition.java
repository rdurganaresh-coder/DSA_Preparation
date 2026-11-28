package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2358_Maximum_Number_of_Groups_Entering_a_Competition {
    public int maximumGroups(int[] grades) {
        int n = grades.length;
        int l = 0, r = n;
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (1L * mid * mid + mid > n * 2L) {
                r = mid - 1;
            } else {
                l = mid;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2358_Maximum_Number_of_Groups_Entering_a_Competition _tcSol = new Solution2358_Maximum_Number_of_Groups_Entering_a_Competition();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grades = [10,6,12,7,3,5]");
        try {
            int[] grades = new int[]{10, 6, 12, 7, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumGroups(grades)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grades = [8,8]");
        try {
            int[] grades = new int[]{8, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumGroups(grades)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}