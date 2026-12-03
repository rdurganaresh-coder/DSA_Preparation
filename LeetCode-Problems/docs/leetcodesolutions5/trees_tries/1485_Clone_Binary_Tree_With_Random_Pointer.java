/**
 * Definition for Node.
 * public class Node {
 *     int val;
 *     Node left;
 *     Node right;
 *     Node random;
 *     Node() {}
 *     Node(int val) { this.val = val; }
 *     Node(int val, Node left, Node right, Node random) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *         this.random = random;
 *     }
 * }
 */

import util.*;

class Solution1485_Clone_Binary_Tree_With_Random_Pointer {
    private Map<Node, NodeCopy> seen;

    public NodeCopy copyRandomBinaryTree(Node root) {
        seen = new HashMap<>();
        return dfs(root);
    }

    private NodeCopy dfs(Node root) {
        if (root == null) {
            return null;
        }
        if (seen.containsKey(root)) {
            return seen.get(root);
        }
        NodeCopy copy = new NodeCopy(root.val);
        seen.put(root, copy);
        copy.left = dfs(root.left);
        copy.right = dfs(root.right);
        copy.random = dfs(root.random);
        return copy;
    }

    // ===== Generated test cases (fallback runner: unsupported types (NodeCopy copyRandomBinaryTree(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1485_Clone_Binary_Tree_With_Random_Pointer (unsupported types (NodeCopy copyRandomBinaryTree(...)))");
        try {
            Solution1485_Clone_Binary_Tree_With_Random_Pointer _tcSol = new Solution1485_Clone_Binary_Tree_With_Random_Pointer();
            Object _res = _tcSol.copyRandomBinaryTree(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
