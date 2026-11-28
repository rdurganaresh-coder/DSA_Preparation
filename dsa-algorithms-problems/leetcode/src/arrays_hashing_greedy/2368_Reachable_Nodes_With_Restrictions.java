package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution2368_Reachable_Nodes_With_Restrictions {
    private List<Integer>[] g;
    private boolean[] vis;

    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        g = new List[n];
        vis = new boolean[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        for (int i : restricted) {
            vis[i] = true;
        }
        return dfs(0);
    }

    private int dfs(int i) {
        vis[i] = true;
        int ans = 1;
        for (int j : g[i]) {
            if (!vis[j]) {
                ans += dfs(j);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2368_Reachable_Nodes_With_Restrictions _tcSol = new Solution2368_Reachable_Nodes_With_Restrictions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]");
        try {
            int n = 7;
            int[][] edges = new int[][]{new int[]{0, 1}, new int[]{1, 2}, new int[]{3, 1}, new int[]{4, 0}, new int[]{0, 5}, new int[]{5, 6}};
            int[] restricted = new int[]{4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reachableNodes(n, edges, restricted)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 7, edges = [[0,1],[0,2],[0,5],[0,4],[3,2],[6,5]], restricted = [4,2,1]");
        try {
            int n = 7;
            int[][] edges = new int[][]{new int[]{0, 1}, new int[]{0, 2}, new int[]{0, 5}, new int[]{0, 4}, new int[]{3, 2}, new int[]{6, 5}};
            int[] restricted = new int[]{4, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reachableNodes(n, edges, restricted)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
