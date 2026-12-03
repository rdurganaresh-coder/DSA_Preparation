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

class Solution1080_Insufficient_Nodes_in_Root_to_Leaf_Paths {
    public TreeNode sufficientSubset(TreeNode root, int limit) {
        if (root == null) {
            return null;
        }
        limit -= root.val;
        if (root.left == null && root.right == null) {
            return limit > 0 ? null : root;
        }
        root.left = sufficientSubset(root.left, limit);
        root.right = sufficientSubset(root.right, limit);
        return root.left == null && root.right == null ? null : root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1080_Insufficient_Nodes_in_Root_to_Leaf_Paths _tcSol = new Solution1080_Insufficient_Nodes_in_Root_to_Leaf_Paths();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14], limit = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, -99, -99, 7, 8, 9, -99, -99, 12, 13, -99, 14});
            int limit = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.sufficientSubset(root, limit))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4,null,null,7,8,9,null,14]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,4,8,11,null,17,4,7,1,null,null,5,3], limit = 22");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 4, 8, 11, null, 17, 4, 7, 1, null, null, 5, 3});
            int limit = 22;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.sufficientSubset(root, limit))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,4,8,11,null,17,4,7,null,null,null,5]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,-3,-5,null,4,null], limit = -1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, -3, -5, null, 4, null});
            int limit = -1;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.sufficientSubset(root, limit))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,-3,4]");
        System.out.println();
    }
}