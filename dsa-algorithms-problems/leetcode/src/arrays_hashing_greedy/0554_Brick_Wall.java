package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0554_Brick_Wall {
    public int leastBricks(List<List<Integer>> wall) {
        Map<Long, Integer> cnt = new HashMap<>();
        for (var row : wall) {
            long s = 0;
            for (int i = 0; i + 1 < row.size(); ++i) {
                s += row.get(i);
                cnt.merge(s, 1, Integer::sum);
            }
        }
        int mx = 0;
        for (var x : cnt.values()) {
            mx = Math.max(mx, x);
        }
        return wall.size() - mx;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0554_Brick_Wall _tcSol = new Solution0554_Brick_Wall();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "wall = [[1,2,2,1],[3,1,2],[1,3,2],[2,4],[3,1,2],[1,3,1,1]]");
        try {
            List<List<Integer>> wall = LeetCodeUtils.list(LeetCodeUtils.list(1, 2, 2, 1), LeetCodeUtils.list(3, 1, 2), LeetCodeUtils.list(1, 3, 2), LeetCodeUtils.list(2, 4), LeetCodeUtils.list(3, 1, 2), LeetCodeUtils.list(1, 3, 1, 1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.leastBricks(wall)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "wall = [[1],[1],[1]]");
        try {
            List<List<Integer>> wall = LeetCodeUtils.list(LeetCodeUtils.list(1), LeetCodeUtils.list(1), LeetCodeUtils.list(1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.leastBricks(wall)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
