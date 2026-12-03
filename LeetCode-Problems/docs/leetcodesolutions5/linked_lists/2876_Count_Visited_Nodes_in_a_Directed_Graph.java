import util.*;

class Solution2876_Count_Visited_Nodes_in_a_Directed_Graph {
    public int[] countVisitedNodes(List<Integer> edges) {
        int n = edges.size();
        int[] ans = new int[n];
        int[] vis = new int[n];
        for (int i = 0; i < n; ++i) {
            if (ans[i] == 0) {
                int cnt = 0, j = i;
                while (vis[j] == 0) {
                    vis[j] = ++cnt;
                    j = edges.get(j);
                }
                int cycle = 0, total = cnt + ans[j];
                if (ans[j] == 0) {
                    cycle = cnt - vis[j] + 1;
                }
                j = i;
                while (ans[j] == 0) {
                    ans[j] = Math.max(total--, cycle);
                    j = edges.get(j);
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2876_Count_Visited_Nodes_in_a_Directed_Graph _tcSol = new Solution2876_Count_Visited_Nodes_in_a_Directed_Graph();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "edges = [1,2,0,0]");
        try {
            List<Integer> edges = LeetCodeUtils.list(1, 2, 0, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVisitedNodes(edges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,3,3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "edges = [1,2,3,4,0]");
        try {
            List<Integer> edges = LeetCodeUtils.list(1, 2, 3, 4, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVisitedNodes(edges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,5,5,5,5]");
        System.out.println();
    }
}