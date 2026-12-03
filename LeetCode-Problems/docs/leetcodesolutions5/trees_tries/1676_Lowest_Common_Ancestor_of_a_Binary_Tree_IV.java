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

class Solution1676_Lowest_Common_Ancestor_of_a_Binary_Tree_IV {
    private Set<Integer> s = new HashSet<>();

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode[] nodes) {
        for (TreeNode node : nodes) {
            s.add(node.val);
        }
        return dfs(root);
    }

    private TreeNode dfs(TreeNode root) {
        if (root == null || s.contains(root.val)) {
            return root;
        }
        TreeNode left = dfs(root.left);
        TreeNode right = dfs(root.right);
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        return root;
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode lowestCommonAncestor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1676_Lowest_Common_Ancestor_of_a_Binary_Tree_IV (unsupported types (TreeNode lowestCommonAncestor(...)))");
        try {
            Solution1676_Lowest_Common_Ancestor_of_a_Binary_Tree_IV _tcSol = new Solution1676_Lowest_Common_Ancestor_of_a_Binary_Tree_IV();
            Object _res = _tcSol.lowestCommonAncestor(null, new TreeNode[0]);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}