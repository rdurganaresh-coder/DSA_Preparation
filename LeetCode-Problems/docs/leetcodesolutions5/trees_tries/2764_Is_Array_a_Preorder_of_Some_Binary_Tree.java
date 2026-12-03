import util.*;

class Solution2764_Is_Array_a_Preorder_of_Some_Binary_Tree {
    private Map<Integer, List<Integer>> g = new HashMap<>();
    private List<List<Integer>> nodes;
    private int k;

    public boolean isPreorder(List<List<Integer>> nodes) {
        this.nodes = nodes;
        for (var node : nodes) {
            g.computeIfAbsent(node.get(1), key -> new ArrayList<>()).add(node.get(0));
        }
        return dfs(nodes.get(0).get(0)) && k == nodes.size();
    }

    private boolean dfs(int i) {
        if (i != nodes.get(k).get(0)) {
            return false;
        }
        ++k;
        for (int j : g.getOrDefault(i, List.of())) {
            if (!dfs(j)) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2764_Is_Array_a_Preorder_of_Some_Binary_Tree _tcSol = new Solution2764_Is_Array_a_Preorder_of_Some_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nodes = [[0,-1],[1,0],[2,0],[3,2],[4,2]]");
        try {
            List<List<Integer>> nodes = LeetCodeUtils.list(LeetCodeUtils.list(0, -1), LeetCodeUtils.list(1, 0), LeetCodeUtils.list(2, 0), LeetCodeUtils.list(3, 2), LeetCodeUtils.list(4, 2));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPreorder(nodes)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nodes = [[0,-1],[1,0],[2,0],[3,1],[4,1]]");
        try {
            List<List<Integer>> nodes = LeetCodeUtils.list(LeetCodeUtils.list(0, -1), LeetCodeUtils.list(1, 0), LeetCodeUtils.list(2, 0), LeetCodeUtils.list(3, 1), LeetCodeUtils.list(4, 1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPreorder(nodes)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}