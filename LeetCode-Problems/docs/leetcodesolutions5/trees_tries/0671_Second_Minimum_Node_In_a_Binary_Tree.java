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

class Solution0671_Second_Minimum_Node_In_a_Binary_Tree {
    private int ans = -1;

    public int findSecondMinimumValue(TreeNode root) {
        dfs(root, root.val);
        return ans;
    }

    private void dfs(TreeNode root, int val) {
        if (root != null) {
            dfs(root.left, val);
            dfs(root.right, val);
            if (root.val > val) {
                ans = ans == -1 ? root.val : Math.min(ans, root.val);
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0671_Second_Minimum_Node_In_a_Binary_Tree _tcSol = new Solution0671_Second_Minimum_Node_In_a_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [2,2,5,null,null,5,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 2, 5, null, null, 5, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSecondMinimumValue(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,2,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 2, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSecondMinimumValue(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}