package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1402_Reducing_Dishes {
    public int maxSatisfaction(int[] satisfaction) {
        Arrays.sort(satisfaction);
        int ans = 0, s = 0;
        for (int i = satisfaction.length - 1; i >= 0; --i) {
            s += satisfaction[i];
            if (s <= 0) {
                break;
            }
            ans += s;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1402_Reducing_Dishes _tcSol = new Solution1402_Reducing_Dishes();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "satisfaction = [-1,-8,0,5,-9]");
        try {
            int[] satisfaction = new int[]{-1, -8, 0, 5, -9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSatisfaction(satisfaction)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "14");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "satisfaction = [4,3,2]");
        try {
            int[] satisfaction = new int[]{4, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSatisfaction(satisfaction)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "satisfaction = [-1,-4,-5]");
        try {
            int[] satisfaction = new int[]{-1, -4, -5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSatisfaction(satisfaction)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}