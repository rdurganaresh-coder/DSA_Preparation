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

class Solution0337_House_Robber_III {
    public int rob(TreeNode root) {
        int[] ans = dfs(root);
        return Math.max(ans[0], ans[1]);
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[2];
        }
        int[] l = dfs(root.left);
        int[] r = dfs(root.right);
        return new int[] {root.val + l[1] + r[1], Math.max(l[0], l[1]) + Math.max(r[0], r[1])};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0337_House_Robber_III _tcSol = new Solution0337_House_Robber_III();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,2,3,null,3,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 2, 3, null, 3, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rob(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,4,5,1,3,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 4, 5, 1, 3, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rob(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}