package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0846_Hand_of_Straights_2 {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int x : hand) {
            tm.merge(x, 1, Integer::sum);
        }
        while (!tm.isEmpty()) {
            int x = tm.firstKey();
            for (int y = x; y < x + groupSize; ++y) {
                int t = tm.merge(y, -1, Integer::sum);
                if (t < 0) {
                    return false;
                }
                if (t == 0) {
                    tm.remove(y);
                }
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0846_Hand_of_Straights_2 _tcSol = new Solution0846_Hand_of_Straights_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "hand = [1,2,3,6,2,3,4,7,8], groupSize = 3");
        try {
            int[] hand = new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8};
            int groupSize = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isNStraightHand(hand, groupSize)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "hand = [1,2,3,4,5], groupSize = 4");
        try {
            int[] hand = new int[]{1, 2, 3, 4, 5};
            int groupSize = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isNStraightHand(hand, groupSize)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
