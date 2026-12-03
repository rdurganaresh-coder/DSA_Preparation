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

class Solution0098_Validate_Binary_Search_Tree {
    private TreeNode prev;

    public boolean isValidBST(TreeNode root) {
        return dfs(root);
    }

    private boolean dfs(TreeNode root) {
        if (root == null) {
            return true;
        }
        if (!dfs(root.left)) {
            return false;
        }
        if (prev != null && prev.val >= root.val) {
            return false;
        }
        prev = root;
        return dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0098_Validate_Binary_Search_Tree _tcSol = new Solution0098_Validate_Binary_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [2,1,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 1, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValidBST(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,1,4,null,null,3,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 1, 4, null, null, 3, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValidBST(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}