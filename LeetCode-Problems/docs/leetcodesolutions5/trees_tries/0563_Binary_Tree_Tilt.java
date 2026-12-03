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

class Solution0563_Binary_Tree_Tilt {
    private int ans;

    public int findTilt(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = dfs(root.left), r = dfs(root.right);
        ans += Math.abs(l - r);
        return l + r + root.val;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0563_Binary_Tree_Tilt _tcSol = new Solution0563_Binary_Tree_Tilt();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTilt(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [4,2,9,3,5,null,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 9, 3, 5, null, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTilt(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [21,7,14,1,1,2,2,3,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{21, 7, 14, 1, 1, 2, 2, 3, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTilt(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}
