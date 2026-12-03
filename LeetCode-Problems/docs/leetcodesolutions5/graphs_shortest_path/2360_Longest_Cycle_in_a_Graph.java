import util.*;

class Solution2360_Longest_Cycle_in_a_Graph {
    public int longestCycle(int[] edges) {
        int n = edges.length;
        boolean[] vis = new boolean[n];
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            if (vis[i]) {
                continue;
            }
            int j = i;
            List<Integer> cycle = new ArrayList<>();
            for (; j != -1 && !vis[j]; j = edges[j]) {
                vis[j] = true;
                cycle.add(j);
            }
            if (j == -1) {
                continue;
            }
            for (int k = 0; k < cycle.size(); ++k) {
                if (cycle.get(k) == j) {
                    ans = Math.max(ans, cycle.size() - k);
                    break;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2360_Longest_Cycle_in_a_Graph _tcSol = new Solution2360_Longest_Cycle_in_a_Graph();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "edges = [3,3,4,2,3]");
        try {
            int[] edges = new int[]{3, 3, 4, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestCycle(edges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "edges = [2,-1,3,1]");
        try {
            int[] edges = new int[]{2, -1, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestCycle(edges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}