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

class Solution0998_Maximum_Binary_Tree_II {
    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
        if (root == null || root.val < val) {
            return new TreeNode(val, root, null);
        }
        root.right = insertIntoMaxTree(root.right, val);
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0998_Maximum_Binary_Tree_II _tcSol = new Solution0998_Maximum_Binary_Tree_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,1,3,null,null,2], val = 5");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 1, 3, null, null, 2});
            int val = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.insertIntoMaxTree(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,4,null,1,3,null,null,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,2,4,null,1], val = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 2, 4, null, 1});
            int val = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.insertIntoMaxTree(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,2,4,null,1,null,3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [5,2,3,null,1], val = 4");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 2, 3, null, 1});
            int val = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.insertIntoMaxTree(root, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,2,4,null,1,3]");
        System.out.println();
    }
}