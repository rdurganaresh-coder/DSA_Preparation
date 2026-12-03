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

class Solution1602_Find_Nearest_Right_Node_in_Binary_Tree_2 {
    private TreeNode u;
    private TreeNode ans;
    private int d;

    public TreeNode findNearestRightNode(TreeNode root, TreeNode u) {
        this.u = u;
        dfs(root, 1);
        return ans;
    }

    private void dfs(TreeNode root, int i) {
        if (root == null || ans != null) {
            return;
        }
        if (d == i) {
            ans = root;
            return;
        }
        if (root == u) {
            d = i;
            return;
        }
        dfs(root.left, i + 1);
        dfs(root.right, i + 1);
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode findNearestRightNode(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1602_Find_Nearest_Right_Node_in_Binary_Tree_2 (unsupported types (TreeNode findNearestRightNode(...)))");
        try {
            Solution1602_Find_Nearest_Right_Node_in_Binary_Tree_2 _tcSol = new Solution1602_Find_Nearest_Right_Node_in_Binary_Tree_2();
            Object _res = _tcSol.findNearestRightNode(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}