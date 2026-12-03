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

class Solution1666_Change_the_Root_of_a_Binary_Tree {
    public Node flipBinaryTree(Node root, Node leaf) {
        Node cur = leaf;
        Node p = cur.parent;
        while (cur != root) {
            Node gp = p.parent;
            if (cur.left != null) {
                cur.right = cur.left;
            }
            cur.left = p;
            p.parent = cur;
            if (p.left == cur) {
                p.left = null;
            } else if (p.right == cur) {
                p.right = null;
            }
            cur = p;
            p = gp;
        }
        leaf.parent = null;
        return leaf;
    }

    // ===== Generated test cases (fallback runner: unsupported types (Node flipBinaryTree(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1666_Change_the_Root_of_a_Binary_Tree (unsupported types (Node flipBinaryTree(...)))");
        try {
            Solution1666_Change_the_Root_of_a_Binary_Tree _tcSol = new Solution1666_Change_the_Root_of_a_Binary_Tree();
            Object _res = _tcSol.flipBinaryTree(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}