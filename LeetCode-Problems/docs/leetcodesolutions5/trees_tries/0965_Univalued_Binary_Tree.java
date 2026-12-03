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

class Solution0965_Univalued_Binary_Tree {
    private int x;

    public boolean isUnivalTree(TreeNode root) {
        x = root.val;
        return dfs(root);
    }

    private boolean dfs(TreeNode root) {
        if (root == null) {
            return true;
        }
        return root.val == x && dfs(root.left) && dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0965_Univalued_Binary_Tree _tcSol = new Solution0965_Univalued_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,1,1,1,1,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 1, 1, 1, 1, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isUnivalTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,2,2,5,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 2, 2, 5, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isUnivalTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
