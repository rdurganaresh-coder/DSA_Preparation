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

class Solution1373_Maximum_Sum_BST_in_Binary_Tree {
    private int ans;
    private final int inf = 1 << 30;

    public int maxSumBST(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[] {1, inf, -inf, 0};
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        int v = root.val;
        if (l[0] == 1 && r[0] == 1 && l[2] < v && r[1] > v) {
            int s = v + l[3] + r[3];
            ans = Math.max(ans, s);
            return new int[] {1, Math.min(l[1], v), Math.max(r[2], v), s};
        }
        return new int[4];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1373_Maximum_Sum_BST_in_Binary_Tree _tcSol = new Solution1373_Maximum_Sum_BST_in_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 4, 3, 2, 4, 2, 5, null, null, null, null, null, null, 4, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSumBST(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [4,3,null,1,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 3, null, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSumBST(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [-4,-2,-5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{-4, -2, -5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSumBST(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}