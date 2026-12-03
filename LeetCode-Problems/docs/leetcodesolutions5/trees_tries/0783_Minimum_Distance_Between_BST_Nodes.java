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

class Solution0783_Minimum_Distance_Between_BST_Nodes {
    private final int inf = 1 << 30;
    private int ans = inf;
    private int pre = -inf;

    public int minDiffInBST(TreeNode root) {
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        ans = Math.min(ans, root.val - pre);
        pre = root.val;
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0783_Minimum_Distance_Between_BST_Nodes _tcSol = new Solution0783_Minimum_Distance_Between_BST_Nodes();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,6,1,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 6, 1, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDiffInBST(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,0,48,null,null,12,49]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 0, 48, null, null, 12, 49});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDiffInBST(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}