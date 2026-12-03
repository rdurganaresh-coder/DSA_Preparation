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

class Solution1145_Binary_Tree_Coloring_Game {
    public boolean btreeGameWinningMove(TreeNode root, int n, int x) {
        TreeNode node = dfs(root, x);
        int l = count(node.left);
        int r = count(node.right);
        return Math.max(Math.max(l, r), n - l - r - 1) > n / 2;
    }

    private TreeNode dfs(TreeNode root, int x) {
        if (root == null || root.val == x) {
            return root;
        }
        TreeNode node = dfs(root.left, x);
        return node == null ? dfs(root.right, x) : node;
    }

    private int count(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + count(root.left) + count(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1145_Binary_Tree_Coloring_Game _tcSol = new Solution1145_Binary_Tree_Coloring_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4,5,6,7,8,9,10,11], n = 11, x = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11});
            int n = 11;
            int x = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.btreeGameWinningMove(root, n, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3], n = 3, x = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            int n = 3;
            int x = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.btreeGameWinningMove(root, n, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}