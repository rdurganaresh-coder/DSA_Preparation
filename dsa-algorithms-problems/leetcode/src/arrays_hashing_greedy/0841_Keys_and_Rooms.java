package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution0841_Keys_and_Rooms {
    private int cnt;
    private boolean[] vis;
    private List<List<Integer>> g;

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        g = rooms;
        vis = new boolean[g.size()];
        dfs(0);
        return cnt == g.size();
    }

    private void dfs(int i) {
        if (vis[i]) {
            return;
        }
        vis[i] = true;
        ++cnt;
        for (int j : g.get(i)) {
            dfs(j);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0841_Keys_and_Rooms _tcSol = new Solution0841_Keys_and_Rooms();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "rooms = [[1],[2],[3],[]]");
        try {
            List<List<Integer>> rooms = LeetCodeUtils.list(LeetCodeUtils.list(1), LeetCodeUtils.list(2), LeetCodeUtils.list(3), LeetCodeUtils.list());
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canVisitAllRooms(rooms)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "rooms = [[1,3],[3,0,1],[2],[0]]");
        try {
            List<List<Integer>> rooms = LeetCodeUtils.list(LeetCodeUtils.list(1, 3), LeetCodeUtils.list(3, 0, 1), LeetCodeUtils.list(2), LeetCodeUtils.list(0));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canVisitAllRooms(rooms)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
