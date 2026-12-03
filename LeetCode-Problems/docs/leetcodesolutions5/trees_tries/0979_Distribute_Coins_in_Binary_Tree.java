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

class Solution0979_Distribute_Coins_in_Binary_Tree {
    private int ans;

    public int distributeCoins(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = dfs(root.left);
        int right = dfs(root.right);
        ans += Math.abs(left) + Math.abs(right);
        return left + right + root.val - 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0979_Distribute_Coins_in_Binary_Tree _tcSol = new Solution0979_Distribute_Coins_in_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,0,0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 0, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distributeCoins(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0,3,0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 3, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distributeCoins(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}