package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1921_Eliminate_Maximum_Number_of_Monsters {
    public int eliminateMaximum(int[] dist, int[] speed) {
        int n = dist.length;
        int[] times = new int[n];
        for (int i = 0; i < n; ++i) {
            times[i] = (dist[i] - 1) / speed[i];
        }
        Arrays.sort(times);
        for (int i = 0; i < n; ++i) {
            if (times[i] < i) {
                return i;
            }
        }
        return n;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1921_Eliminate_Maximum_Number_of_Monsters _tcSol = new Solution1921_Eliminate_Maximum_Number_of_Monsters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "dist = [1,3,4], speed = [1,1,1]");
        try {
            int[] dist = new int[]{1, 3, 4};
            int[] speed = new int[]{1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.eliminateMaximum(dist, speed)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "dist = [1,1,2,3], speed = [1,1,1,1]");
        try {
            int[] dist = new int[]{1, 1, 2, 3};
            int[] speed = new int[]{1, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.eliminateMaximum(dist, speed)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "dist = [3,2,4], speed = [5,3,2]");
        try {
            int[] dist = new int[]{3, 2, 4};
            int[] speed = new int[]{5, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.eliminateMaximum(dist, speed)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}