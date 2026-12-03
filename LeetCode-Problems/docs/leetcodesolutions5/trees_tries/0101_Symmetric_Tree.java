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

class Solution0101_Symmetric_Tree {
    public boolean isSymmetric(TreeNode root) {
        return dfs(root.left, root.right);
    }

    private boolean dfs(TreeNode root1, TreeNode root2) {
        if (root1 == root2) {
            return true;
        }
        if (root1 == null || root2 == null || root1.val != root2.val) {
            return false;
        }
        return dfs(root1.left, root2.right) && dfs(root1.right, root2.left);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0101_Symmetric_Tree _tcSol = new Solution0101_Symmetric_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,2,3,4,4,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 2, 3, 4, 4, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSymmetric(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,2,null,3,null,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 2, null, 3, null, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSymmetric(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
