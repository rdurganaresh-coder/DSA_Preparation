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

class Solution0510_Inorder_Successor_in_BST_II {
    public Node inorderSuccessor(Node node) {
        if (node.right != null) {
            node = node.right;
            while (node.left != null) {
                node = node.left;
            }
            return node;
        }
        while (node.parent != null && node.parent.right == node) {
            node = node.parent;
        }
        return node.parent;
    }

    // ===== Generated test cases (fallback runner: unsupported types (Node inorderSuccessor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0510_Inorder_Successor_in_BST_II (unsupported types (Node inorderSuccessor(...)))");
        try {
            Solution0510_Inorder_Successor_in_BST_II _tcSol = new Solution0510_Inorder_Successor_in_BST_II();
            Object _res = _tcSol.inorderSuccessor(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}