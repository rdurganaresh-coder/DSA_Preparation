package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0575_Distribute_Candies {
    public int distributeCandies(int[] candyType) {
        Set<Integer> s = new HashSet<>();
        for (int c : candyType) {
            s.add(c);
        }
        return Math.min(candyType.length >> 1, s.size());
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0575_Distribute_Candies _tcSol = new Solution0575_Distribute_Candies();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "candyType = [1,1,2,2,3,3]");
        try {
            int[] candyType = new int[]{1, 1, 2, 2, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distributeCandies(candyType)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "candyType = [1,1,2,3]");
        try {
            int[] candyType = new int[]{1, 1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distributeCandies(candyType)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "candyType = [6,6,6,6]");
        try {
            int[] candyType = new int[]{6, 6, 6, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distributeCandies(candyType)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}