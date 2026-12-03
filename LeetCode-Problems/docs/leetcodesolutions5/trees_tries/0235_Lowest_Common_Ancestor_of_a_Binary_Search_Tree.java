/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

import util.*;

class Solution0235_Lowest_Common_Ancestor_of_a_Binary_Search_Tree {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (true) {
            if (root.val < Math.min(p.val, q.val)) {
                root = root.right;
            } else if (root.val > Math.max(p.val, q.val)) {
                root = root.left;
            } else {
                return root;
            }
        }
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode lowestCommonAncestor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0235_Lowest_Common_Ancestor_of_a_Binary_Search_Tree (unsupported types (TreeNode lowestCommonAncestor(...)))");
        try {
            Solution0235_Lowest_Common_Ancestor_of_a_Binary_Search_Tree _tcSol = new Solution0235_Lowest_Common_Ancestor_of_a_Binary_Search_Tree();
            Object _res = _tcSol.lowestCommonAncestor(null, null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}