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

class Solution0814_Binary_Tree_Pruning {
    public TreeNode pruneTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        root.left = pruneTree(root.left);
        root.right = pruneTree(root.right);
        if (root.val == 0 && root.left == null && root.right == null) {
            return null;
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0814_Binary_Tree_Pruning _tcSol = new Solution0814_Binary_Tree_Pruning();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,0,0,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 0, 0, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.pruneTree(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,0,null,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,0,1,0,0,0,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 0, 1, 0, 0, 0, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.pruneTree(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,1,null,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,1,0,1,1,0,1,0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 1, 0, 1, 1, 0, 1, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.pruneTree(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,0,1,1,null,1]");
        System.out.println();
    }
}