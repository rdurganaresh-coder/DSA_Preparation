package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

class Solution0841_Keys_and_Rooms_3 {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] vis = new boolean[n];
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(0);
        while (!stk.isEmpty()) {
            int i = stk.pop();
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            for (int j : rooms.get(i)) {
                stk.push(j);
            }
        }
        for (boolean v : vis) {
            if (!v) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0841_Keys_and_Rooms_3 _tcSol = new Solution0841_Keys_and_Rooms_3();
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
