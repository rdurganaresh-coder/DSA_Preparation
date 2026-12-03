/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public List<Node> children;


    public Node() {
        children = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        children = new ArrayList<Node>();
    }

    public Node(int _val,ArrayList<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution1506_Find_Root_of_N_Ary_Tree {
    public Node findRoot(List<Node> tree) {
        int x = 0;
        for (Node node : tree) {
            x ^= node.val;
            for (Node child : node.children) {
                x ^= child.val;
            }
        }
        for (int i = 0;; ++i) {
            if (tree.get(i).val == x) {
                return tree.get(i);
            }
        }
    }

    // ===== Generated test cases (fallback runner: unsupported types (Node findRoot(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1506_Find_Root_of_N_Ary_Tree (unsupported types (Node findRoot(...)))");
        try {
            Solution1506_Find_Root_of_N_Ary_Tree _tcSol = new Solution1506_Find_Root_of_N_Ary_Tree();
            Object _res = _tcSol.findRoot(new java.util.ArrayList<>());
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}