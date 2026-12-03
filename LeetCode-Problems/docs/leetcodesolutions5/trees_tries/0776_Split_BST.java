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

class Solution0776_Split_BST {
    private int t;

    public TreeNode[] splitBST(TreeNode root, int target) {
        t = target;
        return dfs(root);
    }

    private TreeNode[] dfs(TreeNode root) {
        if (root == null) {
            return new TreeNode[] {null, null};
        }
        if (root.val <= t) {
            TreeNode[] ans = dfs(root.right);
            root.right = ans[0];
            ans[0] = root;
            return ans;
        } else {
            TreeNode[] ans = dfs(root.left);
            root.left = ans[1];
            ans[1] = root;
            return ans;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0776_Split_BST _tcSol = new Solution0776_Split_BST();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,6,1,3,5,7], target = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 6, 1, 3, 5, 7});
            int target = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitBST(root, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[2,1],[4,3,6,null,null,5,7]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1], target = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            int target = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitBST(root, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1],[]]");
        System.out.println();
    }
}