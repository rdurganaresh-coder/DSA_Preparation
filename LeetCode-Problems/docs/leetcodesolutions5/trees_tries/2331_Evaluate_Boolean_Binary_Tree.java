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

class Solution2331_Evaluate_Boolean_Binary_Tree {
    public boolean evaluateTree(TreeNode root) {
        if (root.left == null) {
            return root.val == 1;
        }
        if (root.val == 2) {
            return evaluateTree(root.left) || evaluateTree(root.right);
        }
        return evaluateTree(root.left) && evaluateTree(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2331_Evaluate_Boolean_Binary_Tree _tcSol = new Solution2331_Evaluate_Boolean_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [2,1,3,null,null,0,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 1, 3, null, null, 0, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evaluateTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evaluateTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}