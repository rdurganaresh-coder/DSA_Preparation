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

class Solution0687_Longest_Univalue_Path {
    private int ans;

    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = dfs(root.left);
        int r = dfs(root.right);
        l = root.left != null && root.left.val == root.val ? l + 1 : 0;
        r = root.right != null && root.right.val == root.val ? r + 1 : 0;
        ans = Math.max(ans, l + r);
        return Math.max(l, r);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0687_Longest_Univalue_Path _tcSol = new Solution0687_Longest_Univalue_Path();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,4,5,1,1,null,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 4, 5, 1, 1, null, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestUnivaluePath(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,4,5,4,4,null,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 4, 5, 4, 4, null, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestUnivaluePath(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
