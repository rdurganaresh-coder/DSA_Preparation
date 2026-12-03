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

class Solution1740_Find_Distance_in_a_Binary_Tree {
    public int findDistance(TreeNode root, int p, int q) {
        TreeNode g = lca(root, p, q);
        return dfs(g, p) + dfs(g, q);
    }

    private int dfs(TreeNode root, int v) {
        if (root == null) {
            return -1;
        }
        if (root.val == v) {
            return 0;
        }
        int left = dfs(root.left, v);
        int right = dfs(root.right, v);
        if (left == -1 && right == -1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }

    private TreeNode lca(TreeNode root, int p, int q) {
        if (root == null || root.val == p || root.val == q) {
            return root;
        }
        TreeNode left = lca(root.left, p, q);
        TreeNode right = lca(root.right, p, q);
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1740_Find_Distance_in_a_Binary_Tree _tcSol = new Solution1740_Find_Distance_in_a_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 0");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 5, 1, 6, 2, 0, 8, null, null, 7, 4});
            int p = 5;
            int q = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDistance(root, p, q)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 7");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 5, 1, 6, 2, 0, 8, null, null, 7, 4});
            int p = 5;
            int q = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDistance(root, p, q)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 5");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 5, 1, 6, 2, 0, 8, null, null, 7, 4});
            int p = 5;
            int q = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDistance(root, p, q)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}