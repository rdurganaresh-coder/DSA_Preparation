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

class Solution0129_Sum_Root_to_Leaf_Numbers {
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode root, int s) {
        if (root == null) {
            return 0;
        }
        s = s * 10 + root.val;
        if (root.left == null && root.right == null) {
            return s;
        }
        return dfs(root.left, s) + dfs(root.right, s);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0129_Sum_Root_to_Leaf_Numbers _tcSol = new Solution0129_Sum_Root_to_Leaf_Numbers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumNumbers(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "25");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [4,9,0,5,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 9, 0, 5, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumNumbers(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1026");
        System.out.println();
    }
}