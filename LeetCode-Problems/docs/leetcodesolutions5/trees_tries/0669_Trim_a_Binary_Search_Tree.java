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

class Solution0669_Trim_a_Binary_Search_Tree {
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null) {
            return root;
        }
        if (root.val > high) {
            return trimBST(root.left, low, high);
        }
        if (root.val < low) {
            return trimBST(root.right, low, high);
        }
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0669_Trim_a_Binary_Search_Tree _tcSol = new Solution0669_Trim_a_Binary_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,0,2], low = 1, high = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 0, 2});
            int low = 1;
            int high = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.trimBST(root, low, high))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,0,4,null,2,null,null,1], low = 1, high = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 0, 4, null, 2, null, null, 1});
            int low = 1;
            int high = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.trimBST(root, low, high))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,null,1]");
        System.out.println();
    }
}