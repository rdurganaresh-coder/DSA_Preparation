/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public Node left;
    public Node right;
    public Node parent;
};
*/

class Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III {
    public Node lowestCommonAncestor(Node p, Node q) {
        Set<Node> vis = new HashSet<>();
        for (Node node = p; node != null; node = node.parent) {
            vis.add(node);
        }
        for (Node node = q;; node = node.parent) {
            if (!vis.add(node)) {
                return node;
            }
        }
    }

    // ===== Generated test cases (fallback runner: unsupported types (Node lowestCommonAncestor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III (unsupported types (Node lowestCommonAncestor(...)))");
        try {
            Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III _tcSol = new Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III();
            Object _res = _tcSol.lowestCommonAncestor(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}