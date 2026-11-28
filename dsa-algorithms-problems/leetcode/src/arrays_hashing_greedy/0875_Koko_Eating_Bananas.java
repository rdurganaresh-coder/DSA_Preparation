package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0875_Koko_Eating_Bananas {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = (int) 1e9;
        while (l < r) {
            int mid = (l + r) >> 1;
            int s = 0;
            for (int x : piles) {
                s += (x + mid - 1) / mid;
            }
            if (s <= h) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0875_Koko_Eating_Bananas _tcSol = new Solution0875_Koko_Eating_Bananas();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "piles = [3,6,7,11], h = 8");
        try {
            int[] piles = new int[]{3, 6, 7, 11};
            int h = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minEatingSpeed(piles, h)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "piles = [30,11,23,4,20], h = 5");
        try {
            int[] piles = new int[]{30, 11, 23, 4, 20};
            int h = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minEatingSpeed(piles, h)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "30");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "piles = [30,11,23,4,20], h = 6");
        try {
            int[] piles = new int[]{30, 11, 23, 4, 20};
            int h = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minEatingSpeed(piles, h)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "23");
        System.out.println();
    }
}