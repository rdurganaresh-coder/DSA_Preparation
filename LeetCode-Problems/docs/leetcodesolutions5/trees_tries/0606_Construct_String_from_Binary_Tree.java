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

class Solution0606_Construct_String_from_Binary_Tree {
    public String tree2str(TreeNode root) {
        if (root == null) {
            return "";
        }
        if (root.left == null && root.right == null) {
            return root.val + "";
        }
        if (root.right == null) {
            return root.val + "(" + tree2str(root.left) + ")";
        }
        return root.val + "(" + tree2str(root.left) + ")(" + tree2str(root.right) + ")";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0606_Construct_String_from_Binary_Tree _tcSol = new Solution0606_Construct_String_from_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tree2str(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"1(2(4))(3)\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3,null,4]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, null, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tree2str(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"1(2()(4))(3)\"");
        System.out.println();
    }
}