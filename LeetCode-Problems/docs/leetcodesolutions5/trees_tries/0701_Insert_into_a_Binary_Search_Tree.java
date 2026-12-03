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

class Solution0701_Insert_into_a_Binary_Search_Tree {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (root.val > val) {
            root.left = insertIntoBST(root.left, val);
        } else {
            root.right = insertIntoBST(root.right, val);
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0701_Insert_into_a_Binary_Search_Tree _tcSol = new Solution0701_Insert_into_a_Binary_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,7,1,3], val = 5");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 7, 1, 3});
            int val = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.insertIntoBST(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,7,1,3,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [40,20,60,10,30,50,70], val = 25");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{40, 20, 60, 10, 30, 50, 70});
            int val = 25;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.insertIntoBST(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[40,20,60,10,30,50,70,null,null,25]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [4,2,7,1,3,null,null,null,null,null,null], val = 5");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 7, 1, 3, null, null, null, null, null, null});
            int val = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.insertIntoBST(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,7,1,3,5]");
        System.out.println();
    }
}