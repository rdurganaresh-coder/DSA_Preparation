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

class Solution0543_Diameter_of_Binary_Tree {
    private int ans;

    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = dfs(root.left);
        int r = dfs(root.right);
        ans = Math.max(ans, l + r);
        return 1 + Math.max(l, r);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0543_Diameter_of_Binary_Tree _tcSol = new Solution0543_Diameter_of_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.diameterOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.diameterOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
