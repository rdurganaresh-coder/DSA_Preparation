package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1962_Remove_Stones_to_Minimize_the_Total {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int x : piles) {
            pq.offer(x);
        }
        while (k-- > 0) {
            int x = pq.poll();
            pq.offer(x - x / 2);
        }
        int ans = 0;
        while (!pq.isEmpty()) {
            ans += pq.poll();
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1962_Remove_Stones_to_Minimize_the_Total _tcSol = new Solution1962_Remove_Stones_to_Minimize_the_Total();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "piles = [5,4,9], k = 2");
        try {
            int[] piles = new int[]{5, 4, 9};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minStoneSum(piles, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "piles = [4,3,6,7], k = 3");
        try {
            int[] piles = new int[]{4, 3, 6, 7};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minStoneSum(piles, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}