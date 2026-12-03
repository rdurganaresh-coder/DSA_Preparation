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

class Solution0450_Delete_Node_in_a_BST {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (root.val > key) {
            root.left = deleteNode(root.left, key);
            return root;
        }
        if (root.val < key) {
            root.right = deleteNode(root.right, key);
            return root;
        }
        if (root.left == null) {
            return root.right;
        }
        if (root.right == null) {
            return root.left;
        }
        TreeNode node = root.right;
        while (node.left != null) {
            node = node.left;
        }
        node.left = root.left;
        root = root.right;
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0450_Delete_Node_in_a_BST _tcSol = new Solution0450_Delete_Node_in_a_BST();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,7], key = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, 7});
            int key = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.deleteNode(root, key))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,4,6,2,null,null,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,7], key = 0");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, 7});
            int key = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.deleteNode(root, key))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,3,6,2,4,null,7]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [], key = 0");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{});
            int key = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.deleteNode(root, key))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}