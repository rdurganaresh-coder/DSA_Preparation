package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3160_Find_the_Number_of_Distinct_Colors_Among_the_Balls {
    public int[] queryResults(int limit, int[][] queries) {
        Map<Integer, Integer> g = new HashMap<>();
        Map<Integer, Integer> cnt = new HashMap<>();
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int x = queries[i][0], y = queries[i][1];
            cnt.merge(y, 1, Integer::sum);
            if (g.containsKey(x) && cnt.merge(g.get(x), -1, Integer::sum) == 0) {
                cnt.remove(g.get(x));
            }
            g.put(x, y);
            ans[i] = cnt.size();
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3160_Find_the_Number_of_Distinct_Colors_Among_the_Balls _tcSol = new Solution3160_Find_the_Number_of_Distinct_Colors_Among_the_Balls();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "limit = 4, queries = [[1,4],[2,5],[1,3],[3,4]]");
        try {
            int limit = 4;
            int[][] queries = new int[][]{new int[]{1, 4}, new int[]{2, 5}, new int[]{1, 3}, new int[]{3, 4}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.queryResults(limit, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,2,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "limit = 4, queries = [[0,1],[1,2],[2,2],[3,4],[4,5]]");
        try {
            int limit = 4;
            int[][] queries = new int[][]{new int[]{0, 1}, new int[]{1, 2}, new int[]{2, 2}, new int[]{3, 4}, new int[]{4, 5}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.queryResults(limit, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,2,3,4]");
        System.out.println();
    }
}