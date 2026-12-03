/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
import util.*;

class Solution0285_Inorder_Successor_in_BST {
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        TreeNode ans = null;
        while (root != null) {
            if (root.val > p.val) {
                ans = root;
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode inorderSuccessor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0285_Inorder_Successor_in_BST (unsupported types (TreeNode inorderSuccessor(...)))");
        try {
            Solution0285_Inorder_Successor_in_BST _tcSol = new Solution0285_Inorder_Successor_in_BST();
            Object _res = _tcSol.inorderSuccessor(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}