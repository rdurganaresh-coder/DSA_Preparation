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

class Solution0700_Search_in_a_Binary_Search_Tree {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return root;
        }
        return root.val > val ? searchBST(root.left, val) : searchBST(root.right, val);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0700_Search_in_a_Binary_Search_Tree _tcSol = new Solution0700_Search_in_a_Binary_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,7,1,3], val = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 7, 1, 3});
            int val = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.searchBST(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,1,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [4,2,7,1,3], val = 5");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 7, 1, 3});
            int val = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.searchBST(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}