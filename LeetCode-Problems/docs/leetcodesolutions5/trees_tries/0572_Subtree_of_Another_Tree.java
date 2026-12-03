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

class Solution0572_Subtree_of_Another_Tree {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) {
            return false;
        }
        return same(root, subRoot) || isSubtree(root.left, subRoot)
            || isSubtree(root.right, subRoot);
    }

    private boolean same(TreeNode p, TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        return p.val == q.val && same(p.left, q.left) && same(p.right, q.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0572_Subtree_of_Another_Tree _tcSol = new Solution0572_Subtree_of_Another_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,4,5,1,2], subRoot = [4,1,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 4, 5, 1, 2});
            TreeNode subRoot = LeetCodeUtils.tree(new Integer[]{4, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSubtree(root, subRoot)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 4, 5, 1, 2, null, null, null, null, 0});
            TreeNode subRoot = LeetCodeUtils.tree(new Integer[]{4, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSubtree(root, subRoot)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
