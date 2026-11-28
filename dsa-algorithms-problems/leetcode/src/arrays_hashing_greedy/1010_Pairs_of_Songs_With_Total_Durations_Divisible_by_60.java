package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1010_Pairs_of_Songs_With_Total_Durations_Divisible_by_60 {
    public int numPairsDivisibleBy60(int[] time) {
        int[] cnt = new int[60];
        int ans = 0;
        for (int x : time) {
            x %= 60;
            int y = (60 - x) % 60;
            ans += cnt[y];
            ++cnt[x];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1010_Pairs_of_Songs_With_Total_Durations_Divisible_by_60 _tcSol = new Solution1010_Pairs_of_Songs_With_Total_Durations_Divisible_by_60();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "time = [30,20,150,100,40]");
        try {
            int[] time = new int[]{30, 20, 150, 100, 40};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numPairsDivisibleBy60(time)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "time = [60,60,60]");
        try {
            int[] time = new int[]{60, 60, 60};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numPairsDivisibleBy60(time)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
