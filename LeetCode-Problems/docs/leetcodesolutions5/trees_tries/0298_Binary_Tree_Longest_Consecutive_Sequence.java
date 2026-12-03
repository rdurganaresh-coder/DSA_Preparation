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

class Solution0298_Binary_Tree_Longest_Consecutive_Sequence {
    private int ans;

    public int longestConsecutive(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = dfs(root.left) + 1;
        int r = dfs(root.right) + 1;
        if (root.left != null && root.left.val - root.val != 1) {
            l = 1;
        }
        if (root.right != null && root.right.val - root.val != 1) {
            r = 1;
        }
        int t = Math.max(l, r);
        ans = Math.max(ans, t);
        return t;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0298_Binary_Tree_Longest_Consecutive_Sequence _tcSol = new Solution0298_Binary_Tree_Longest_Consecutive_Sequence();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,3,2,4,null,null,null,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 3, 2, 4, null, null, null, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestConsecutive(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,null,3,2,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, null, 3, 2, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestConsecutive(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}