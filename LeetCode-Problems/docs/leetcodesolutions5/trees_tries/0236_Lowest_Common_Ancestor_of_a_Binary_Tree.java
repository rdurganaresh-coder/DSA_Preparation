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

class Solution0236_Lowest_Common_Ancestor_of_a_Binary_Tree {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        var left = lowestCommonAncestor(root.left, p, q);
        var right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left == null ? right : left;
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode lowestCommonAncestor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0236_Lowest_Common_Ancestor_of_a_Binary_Tree (unsupported types (TreeNode lowestCommonAncestor(...)))");
        try {
            Solution0236_Lowest_Common_Ancestor_of_a_Binary_Tree _tcSol = new Solution0236_Lowest_Common_Ancestor_of_a_Binary_Tree();
            Object _res = _tcSol.lowestCommonAncestor(null, null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}