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

class Solution1325_Delete_Leaves_With_a_Given_Value {
    public TreeNode removeLeafNodes(TreeNode root, int target) {
        if (root == null) {
            return null;
        }
        root.left = removeLeafNodes(root.left, target);
        root.right = removeLeafNodes(root.right, target);
        if (root.left == null && root.right == null && root.val == target) {
            return null;
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1325_Delete_Leaves_With_a_Given_Value _tcSol = new Solution1325_Delete_Leaves_With_a_Given_Value();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,2,null,2,4], target = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 2, null, 2, 4});
            int target = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.removeLeafNodes(root, target))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,3,null,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,3,3,3,2], target = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 3, 3, 2});
            int target = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.removeLeafNodes(root, target))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3,null,null,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,null,2,null,2], target = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, null, 2, null, 2});
            int target = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.removeLeafNodes(root, target))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();
    }
}