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

class Solution0968_Binary_Tree_Cameras {
    public int minCameraCover(TreeNode root) {
        int[] ans = dfs(root);
        return Math.min(ans[0], ans[1]);
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[] {1 << 29, 0, 0};
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        int a = 1 + Math.min(Math.min(l[0], l[1]), l[2]) + Math.min(Math.min(r[0], r[1]), r[2]);
        int b = Math.min(Math.min(l[0] + r[1], l[1] + r[0]), l[0] + r[0]);
        int c = l[1] + r[1];
        return new int[] {a, b, c};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0968_Binary_Tree_Cameras _tcSol = new Solution0968_Binary_Tree_Cameras();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [0,0,null,0,0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 0, null, 0, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCameraCover(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0,0,null,0,null,0,null,null,0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 0, null, 0, null, 0, null, null, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCameraCover(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}