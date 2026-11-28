package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0846_Hand_of_Straights {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }
        Arrays.sort(hand);
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : hand) {
            cnt.merge(x, 1, Integer::sum);
        }
        for (int x : hand) {
            if (cnt.getOrDefault(x, 0) > 0) {
                for (int y = x; y < x + groupSize; ++y) {
                    if (cnt.merge(y, -1, Integer::sum) < 0) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0846_Hand_of_Straights _tcSol = new Solution0846_Hand_of_Straights();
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
