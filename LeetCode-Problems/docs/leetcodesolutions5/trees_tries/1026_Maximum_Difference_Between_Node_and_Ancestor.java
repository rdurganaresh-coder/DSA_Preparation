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

class Solution1026_Maximum_Difference_Between_Node_and_Ancestor {
    private int ans;

    public int maxAncestorDiff(TreeNode root) {
        dfs(root, root.val, root.val);
        return ans;
    }

    private void dfs(TreeNode root, int mi, int mx) {
        if (root == null) {
            return;
        }
        int x = Math.max(Math.abs(mi - root.val), Math.abs(mx - root.val));
        ans = Math.max(ans, x);
        mi = Math.min(mi, root.val);
        mx = Math.max(mx, root.val);
        dfs(root.left, mi, mx);
        dfs(root.right, mi, mx);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1026_Maximum_Difference_Between_Node_and_Ancestor _tcSol = new Solution1026_Maximum_Difference_Between_Node_and_Ancestor();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [8,3,10,1,6,null,14,null,null,4,7,13]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{8, 3, 10, 1, 6, null, 14, null, null, 4, 7, 13});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxAncestorDiff(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,null,2,null,0,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 2, null, 0, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxAncestorDiff(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}