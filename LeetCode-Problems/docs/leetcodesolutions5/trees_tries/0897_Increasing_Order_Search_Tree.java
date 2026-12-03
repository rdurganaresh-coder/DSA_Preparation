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

class Solution0897_Increasing_Order_Search_Tree {
    private TreeNode prev;
    public TreeNode increasingBST(TreeNode root) {
        TreeNode dummy = new TreeNode(0, null, root);
        prev = dummy;
        dfs(root);
        return dummy.right;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        prev.right = root;
        root.left = null;
        prev = root;
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0897_Increasing_Order_Search_Tree _tcSol = new Solution0897_Increasing_Order_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,8,1,null,null,null,7,9]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, 8, 1, null, null, null, 7, 9});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.increasingBST(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,2,null,3,null,4,null,5,null,6,null,7,null,8,null,9]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,1,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 1, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.increasingBST(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,5,null,7]");
        System.out.println();
    }
}