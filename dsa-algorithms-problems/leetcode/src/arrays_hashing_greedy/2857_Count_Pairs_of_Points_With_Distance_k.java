package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2857_Count_Pairs_of_Points_With_Distance_k {
    public int countPairs(List<List<Integer>> coordinates, int k) {
        Map<List<Integer>, Integer> cnt = new HashMap<>();
        int ans = 0;
        for (var c : coordinates) {
            int x2 = c.get(0), y2 = c.get(1);
            for (int a = 0; a <= k; ++a) {
                int b = k - a;
                int x1 = a ^ x2, y1 = b ^ y2;
                ans += cnt.getOrDefault(List.of(x1, y1), 0);
            }
            cnt.merge(c, 1, Integer::sum);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2857_Count_Pairs_of_Points_With_Distance_k _tcSol = new Solution2857_Count_Pairs_of_Points_With_Distance_k();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "coordinates = [[1,2],[4,2],[1,3],[5,2]], k = 5");
        try {
            List<List<Integer>> coordinates = LeetCodeUtils.list(LeetCodeUtils.list(1, 2), LeetCodeUtils.list(4, 2), LeetCodeUtils.list(1, 3), LeetCodeUtils.list(5, 2));
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPairs(coordinates, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "coordinates = [[1,3],[1,3],[1,3],[1,3],[1,3]], k = 0");
        try {
            List<List<Integer>> coordinates = LeetCodeUtils.list(LeetCodeUtils.list(1, 3), LeetCodeUtils.list(1, 3), LeetCodeUtils.list(1, 3), LeetCodeUtils.list(1, 3), LeetCodeUtils.list(1, 3));
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPairs(coordinates, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}