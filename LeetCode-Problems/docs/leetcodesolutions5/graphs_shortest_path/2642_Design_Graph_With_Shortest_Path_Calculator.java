import util.*;

class Graph2642 {
    private int n;
    private int[][] g;
    private final int inf = 1 << 29;

    public Graph2642(int n, int[][] edges) {
        this.n = n;
        g = new int[n][n];
        for (var f : g) {
            Arrays.fill(f, inf);
        }
        for (int[] e : edges) {
            int f = e[0], t = e[1], c = e[2];
            g[f][t] = c;
        }
    }

    public void addEdge(int[] edge) {
        int f = edge[0], t = edge[1], c = edge[2];
        g[f][t] = c;
    }

    public int shortestPath(int node1, int node2) {
        int[] dist = new int[n];
        boolean[] vis = new boolean[n];
        Arrays.fill(dist, inf);
        dist[node1] = 0;
        for (int i = 0; i < n; ++i) {
            int t = -1;
            for (int j = 0; j < n; ++j) {
                if (!vis[j] && (t == -1 || dist[t] > dist[j])) {
                    t = j;
                }
            }
            vis[t] = true;
            for (int j = 0; j < n; ++j) {
                dist[j] = Math.min(dist[j], dist[t] + g[t][j]);
            }
        }
        return dist[node2] >= inf ? -1 : dist[node2];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Graph\", \"shortestPath\", \"shortestPath\", \"addEdge\", \"shortestPath\"] [[4, [[0, 2, 5], [0, 1, 2], [1, 2, 1], [3, 0, 3]]], [3, 2], [0, 3], [[1, 3, 4]], [0, 3]]");
        try {
            Graph2642 _o = new Graph2642(4, new int[][]{new int[]{0, 2, 5}, new int[]{0, 1, 2}, new int[]{1, 2, 1}, new int[]{3, 0, 3}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.shortestPath(3, 2)));
            _r.add(LeetCodeUtils.show(_o.shortestPath(0, 3)));
            _o.addEdge(new int[]{1, 3, 4});
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.shortestPath(0, 3)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 6, -1, null, 6]");
        System.out.println();
    }
}

/**
 * Your Graph2642 object will be instantiated and called as such:
 * Graph2642 obj = new Graph2642(n, edges);
 * obj.addEdge(edge);
 * int param_2 = obj.shortestPath(node1,node2);
 */