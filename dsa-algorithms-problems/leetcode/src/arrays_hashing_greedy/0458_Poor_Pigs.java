package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0458_Poor_Pigs {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int base = minutesToTest / minutesToDie + 1;
        int res = 0;
        for (int p = 1; p < buckets; p *= base) {
            ++res;
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0458_Poor_Pigs _tcSol = new Solution0458_Poor_Pigs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "buckets = 4, minutesToDie = 15, minutesToTest = 15");
        try {
            int buckets = 4;
            int minutesToDie = 15;
            int minutesToTest = 15;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.poorPigs(buckets, minutesToDie, minutesToTest)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "buckets = 4, minutesToDie = 15, minutesToTest = 30");
        try {
            int buckets = 4;
            int minutesToDie = 15;
            int minutesToTest = 30;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.poorPigs(buckets, minutesToDie, minutesToTest)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}