package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1503_Last_Moment_Before_All_Ants_Fall_Out_of_a_Plank {
    public int getLastMoment(int n, int[] left, int[] right) {
        int ans = 0;
        for (int x : left) {
            ans = Math.max(ans, x);
        }
        for (int x : right) {
            ans = Math.max(ans, n - x);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1503_Last_Moment_Before_All_Ants_Fall_Out_of_a_Plank _tcSol = new Solution1503_Last_Moment_Before_All_Ants_Fall_Out_of_a_Plank();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 4, left = [4,3], right = [0,1]");
        try {
            int n = 4;
            int[] left = new int[]{4, 3};
            int[] right = new int[]{0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getLastMoment(n, left, right)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 7, left = [], right = [0,1,2,3,4,5,6,7]");
        try {
            int n = 7;
            int[] left = new int[]{};
            int[] right = new int[]{0, 1, 2, 3, 4, 5, 6, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getLastMoment(n, left, right)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 7, left = [0,1,2,3,4,5,6,7], right = []");
        try {
            int n = 7;
            int[] left = new int[]{0, 1, 2, 3, 4, 5, 6, 7};
            int[] right = new int[]{};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getLastMoment(n, left, right)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}