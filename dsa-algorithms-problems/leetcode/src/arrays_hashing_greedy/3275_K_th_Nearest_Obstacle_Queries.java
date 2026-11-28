package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3275_K_th_Nearest_Obstacle_Queries {
    public int[] resultsArray(int[][] queries, int k) {
        int n = queries.length;
        int[] ans = new int[n];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; ++i) {
            int x = Math.abs(queries[i][0]) + Math.abs(queries[i][1]);
            pq.offer(x);
            if (i >= k) {
                pq.poll();
            }
            ans[i] = i >= k - 1 ? pq.peek() : -1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3275_K_th_Nearest_Obstacle_Queries _tcSol = new Solution3275_K_th_Nearest_Obstacle_Queries();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "queries = [[1,2],[3,4],[2,3],[-3,0]], k = 2");
        try {
            int[][] queries = new int[][]{new int[]{1, 2}, new int[]{3, 4}, new int[]{2, 3}, new int[]{-3, 0}};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.resultsArray(queries, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1,7,5,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "queries = [[5,5],[4,4],[3,3]], k = 1");
        try {
            int[][] queries = new int[][]{new int[]{5, 5}, new int[]{4, 4}, new int[]{3, 3}};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.resultsArray(queries, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[10,8,6]");
        System.out.println();
    }
}
