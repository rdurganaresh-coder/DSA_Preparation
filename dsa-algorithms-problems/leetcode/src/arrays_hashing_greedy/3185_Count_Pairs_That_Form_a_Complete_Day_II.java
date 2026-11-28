package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3185_Count_Pairs_That_Form_a_Complete_Day_II {
    public long countCompleteDayPairs(int[] hours) {
        int[] cnt = new int[24];
        long ans = 0;
        for (int x : hours) {
            ans += cnt[(24 - x % 24) % 24];
            ++cnt[x % 24];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3185_Count_Pairs_That_Form_a_Complete_Day_II _tcSol = new Solution3185_Count_Pairs_That_Form_a_Complete_Day_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "hours = [12,12,30,24,24]");
        try {
            int[] hours = new int[]{12, 12, 30, 24, 24};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countCompleteDayPairs(hours)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "hours = [72,48,24,3]");
        try {
            int[] hours = new int[]{72, 48, 24, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countCompleteDayPairs(hours)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}