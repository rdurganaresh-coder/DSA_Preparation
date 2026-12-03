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

class Solution1038_Binary_Search_Tree_to_Greater_Sum_Tree {
    private int s;

    public TreeNode bstToGst(TreeNode root) {
        dfs(root);
        return root;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.right);
        s += root.val;
        root.val = s;
        dfs(root.left);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1038_Binary_Search_Tree_to_Greater_Sum_Tree _tcSol = new Solution1038_Binary_Search_Tree_to_Greater_Sum_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.bstToGst(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.bstToGst(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,1]");
        System.out.println();
    }
}