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

class Solution0114_Flatten_Binary_Tree_to_Linked_List {
    public void flatten(TreeNode root) {
        while (root != null) {
            if (root.left != null) {
                TreeNode pre = root.left;
                while (pre.right != null) {
                    pre = pre.right;
                }

                pre.right = root.right;

                root.right = root.left;
                root.left = null;
            }
            root = root.right;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0114_Flatten_Binary_Tree_to_Linked_List _tcSol = new Solution0114_Flatten_Binary_Tree_to_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,5,3,4,null,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 5, 3, 4, null, 6});
            _tcSol.flatten(root);
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,2,null,3,null,4,null,5,null,6]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = []");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{});
            _tcSol.flatten(root);
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0});
            _tcSol.flatten(root);
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0]");
        System.out.println();
    }
}