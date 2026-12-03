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

class Solution1644_Lowest_Common_Ancestor_of_a_Binary_Tree_II {
    private TreeNode ans;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root, p, q);
        return ans;
    }

    private boolean dfs(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return false;
        }
        boolean l = dfs(root.left, p, q);
        boolean r = dfs(root.right, p, q);
        if (l && r) {
            ans = root;
        }
        if ((l || r) && (root.val == p.val || root.val == q.val)) {
            ans = root;
        }
        return l || r || root.val == p.val || root.val == q.val;
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode lowestCommonAncestor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1644_Lowest_Common_Ancestor_of_a_Binary_Tree_II (unsupported types (TreeNode lowestCommonAncestor(...)))");
        try {
            Solution1644_Lowest_Common_Ancestor_of_a_Binary_Tree_II _tcSol = new Solution1644_Lowest_Common_Ancestor_of_a_Binary_Tree_II();
            Object _res = _tcSol.lowestCommonAncestor(null, null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}