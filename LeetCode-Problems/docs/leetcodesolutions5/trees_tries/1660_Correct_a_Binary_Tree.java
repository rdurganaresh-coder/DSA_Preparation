/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import util.*;

class Solution1660_Correct_a_Binary_Tree {
    private Set<TreeNode> vis = new HashSet<>();

    public TreeNode correctBinaryTree(TreeNode root) {
        return dfs(root);
    }

    private TreeNode dfs(TreeNode root) {
        if (root == null || vis.contains(root.right)) {
            return null;
        }
        vis.add(root);
        root.right = dfs(root.right);
        root.left = dfs(root.left);
        return root;
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode correctBinaryTree(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1660_Correct_a_Binary_Tree (unsupported types (TreeNode correctBinaryTree(...)))");
        try {
            Solution1660_Correct_a_Binary_Tree _tcSol = new Solution1660_Correct_a_Binary_Tree();
            Object _res = _tcSol.correctBinaryTree(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}