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

class Solution2773_Height_of_Special_Binary_Tree {
    private int ans;

    public int heightOfTree(TreeNode root) {
        dfs(root, 0);
        return ans;
    }

    private void dfs(TreeNode root, int d) {
        ans = Math.max(ans, d++);
        if (root.left != null && root.left.right != root) {
            dfs(root.left, d);
        }
        if (root.right != null && root.right.left != root) {
            dfs(root.right, d);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2773_Height_of_Special_Binary_Tree _tcSol = new Solution2773_Height_of_Special_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,null,null,4,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, null, null, 4, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.heightOfTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.heightOfTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,3,null,null,4,null,5,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, null, null, 4, null, 5, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.heightOfTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}