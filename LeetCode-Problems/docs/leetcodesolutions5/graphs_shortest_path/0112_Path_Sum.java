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

class Solution0112_Path_Sum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return dfs(root, targetSum);
    }

    private boolean dfs(TreeNode root, int s) {
        if (root == null) {
            return false;
        }
        s -= root.val;
        if (root.left == null && root.right == null && s == 0) {
            return true;
        }
        return dfs(root.left, s) || dfs(root.right, s);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0112_Path_Sum _tcSol = new Solution0112_Path_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1});
            int targetSum = 22;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasPathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3], targetSum = 5");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            int targetSum = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasPathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [], targetSum = 0");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{});
            int targetSum = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasPathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}