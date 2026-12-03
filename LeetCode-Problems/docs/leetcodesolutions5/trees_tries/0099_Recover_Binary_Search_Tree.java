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

class Solution0099_Recover_Binary_Search_Tree {
    private TreeNode prev;
    private TreeNode first;
    private TreeNode second;

    public void recoverTree(TreeNode root) {
        dfs(root);
        int t = first.val;
        first.val = second.val;
        second.val = t;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        if (prev != null && prev.val > root.val) {
            if (first == null) {
                first = prev;
            }
            second = root;
        }
        prev = root;
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0099_Recover_Binary_Search_Tree _tcSol = new Solution0099_Recover_Binary_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,3,null,null,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, null, null, 2});
            _tcSol.recoverTree(root);
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,1,null,null,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,1,4,null,null,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 1, 4, null, null, 2});
            _tcSol.recoverTree(root);
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,1,4,null,null,3]");
        System.out.println();
    }
}