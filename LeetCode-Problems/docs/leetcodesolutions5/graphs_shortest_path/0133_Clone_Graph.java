/*
// Definition for a GraphNode.
import util.*;

class GraphNode {
    public int val;
    public List<GraphNode> neighbors;
    public GraphNode() {
        val = 0;
        neighbors = new ArrayList<GraphNode>();
    }
    public GraphNode(int _val) {
        val = _val;
        neighbors = new ArrayList<GraphNode>();
    }
    public GraphNode(int _val, ArrayList<GraphNode> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution0133_Clone_Graph {
    private Map<GraphNode, GraphNode> g = new HashMap<>();

    public GraphNode cloneGraph(GraphNode node) {
        return dfs(node);
    }

    private GraphNode dfs(GraphNode node) {
        if (node == null) {
            return null;
        }
        GraphNode cloned = g.get(node);
        if (cloned == null) {
            cloned = new GraphNode(node.val);
            g.put(node, cloned);
            for (GraphNode nxt : node.neighbors) {
                cloned.neighbors.add(dfs(nxt));
            }
        }
        return cloned;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0133_Clone_Graph _tcSol = new Solution0133_Clone_Graph();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "adjList = [[2,4],[1,3],[2,4],[1,3]]");
        try {
            GraphNode node = LeetCodeUtils.graph(new int[][]{new int[]{2, 4}, new int[]{1, 3}, new int[]{2, 4}, new int[]{1, 3}});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.graphStr(_tcSol.cloneGraph(node))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[2,4],[1,3],[2,4],[1,3]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "adjList = [[]]");
        try {
            GraphNode node = LeetCodeUtils.graph(new int[][]{new int[]{}});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.graphStr(_tcSol.cloneGraph(node))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[]]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "adjList = []");
        try {
            GraphNode node = LeetCodeUtils.graph(new int[][]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.graphStr(_tcSol.cloneGraph(node))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}
