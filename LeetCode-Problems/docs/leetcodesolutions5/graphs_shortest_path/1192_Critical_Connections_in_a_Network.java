import util.*;

class Solution1192_Critical_Connections_in_a_Network {
    private int now;
    private List<Integer>[] g;
    private List<List<Integer>> ans = new ArrayList<>();
    private int[] dfn;
    private int[] low;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        dfn = new int[n];
        low = new int[n];
        for (var e : connections) {
            int a = e.get(0), b = e.get(1);
            g[a].add(b);
            g[b].add(a);
        }
        tarjan(0, -1);
        return ans;
    }

    private void tarjan(int a, int fa) {
        dfn[a] = low[a] = ++now;
        for (int b : g[a]) {
            if (b == fa) {
                continue;
            }
            if (dfn[b] == 0) {
                tarjan(b, a);
                low[a] = Math.min(low[a], low[b]);
                if (low[b] > dfn[a]) {
                    ans.add(List.of(a, b));
                }
            } else {
                low[a] = Math.min(low[a], dfn[b]);
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1192_Critical_Connections_in_a_Network _tcSol = new Solution1192_Critical_Connections_in_a_Network();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]");
        try {
            int n = 4;
            List<List<Integer>> connections = LeetCodeUtils.list(LeetCodeUtils.list(0, 1), LeetCodeUtils.list(1, 2), LeetCodeUtils.list(2, 0), LeetCodeUtils.list(1, 3));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.criticalConnections(n, connections)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,3]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 2, connections = [[0,1]]");
        try {
            int n = 2;
            List<List<Integer>> connections = LeetCodeUtils.list(LeetCodeUtils.list(0, 1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.criticalConnections(n, connections)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[0,1]]");
        System.out.println();
    }
}