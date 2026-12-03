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

class Solution1372_Longest_ZigZag_Path_in_a_Binary_Tree {
    private int ans;

    public int longestZigZag(TreeNode root) {
        dfs(root, 0, 0);
        return ans;
    }

    private void dfs(TreeNode root, int l, int r) {
        if (root == null) {
            return;
        }
        ans = Math.max(ans, Math.max(l, r));
        dfs(root.left, r + 1, 0);
        dfs(root.right, 0, l + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1372_Longest_ZigZag_Path_in_a_Binary_Tree _tcSol = new Solution1372_Longest_ZigZag_Path_in_a_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,1,1,1,null,null,1,1,null,1,null,null,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestZigZag(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,1,1,null,1,null,null,1,1,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 1, 1, null, 1, null, null, 1, 1, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestZigZag(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestZigZag(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}