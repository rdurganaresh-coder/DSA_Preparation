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

class Solution0617_Merge_Two_Binary_Trees {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) {
            return root2;
        }
        if (root2 == null) {
            return root1;
        }
        TreeNode node = new TreeNode(root1.val + root2.val);
        node.left = mergeTrees(root1.left, root2.left);
        node.right = mergeTrees(root1.right, root2.right);
        return node;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0617_Merge_Two_Binary_Trees _tcSol = new Solution0617_Merge_Two_Binary_Trees();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 5});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{2, 1, 3, null, 4, null, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.mergeTrees(root1, root2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,4,5,5,4,null,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root1 = [1], root2 = [1,2]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{1});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.mergeTrees(root1, root2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,2]");
        System.out.println();
    }
}