package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1688_Count_of_Matches_in_Tournament {
    public int numberOfMatches(int n) {
        return n - 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1688_Count_of_Matches_in_Tournament _tcSol = new Solution1688_Count_of_Matches_in_Tournament();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 7");
        try {
            int n = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfMatches(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 14");
        try {
            int n = 14;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfMatches(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();
    }
}