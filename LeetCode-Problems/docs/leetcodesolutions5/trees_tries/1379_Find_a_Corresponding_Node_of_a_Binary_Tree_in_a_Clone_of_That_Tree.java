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

class Solution1379_Find_a_Corresponding_Node_of_a_Binary_Tree_in_a_Clone_of_That_Tree {
    private TreeNode target;

    public final TreeNode getTargetCopy(
        final TreeNode original, final TreeNode cloned, final TreeNode target) {
        this.target = target;
        return dfs(original, cloned);
    }

    private TreeNode dfs(TreeNode root1, TreeNode root2) {
        if (root1 == null) {
            return null;
        }
        if (root1 == target) {
            return root2;
        }
        TreeNode res = dfs(root1.left, root2.left);
        return res == null ? dfs(root1.right, root2.right) : res;
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode getTargetCopy(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1379_Find_a_Corresponding_Node_of_a_Binary_Tree_in_a_Clone_of_That_Tree (unsupported types (TreeNode getTargetCopy(...)))");
        try {
            Solution1379_Find_a_Corresponding_Node_of_a_Binary_Tree_in_a_Clone_of_That_Tree _tcSol = new Solution1379_Find_a_Corresponding_Node_of_a_Binary_Tree_in_a_Clone_of_That_Tree();
            Object _res = _tcSol.getTargetCopy(null, null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}