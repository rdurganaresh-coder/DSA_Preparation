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

class Solution1022_Sum_of_Root_To_Leaf_Binary_Numbers {
    public int sumRootToLeaf(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode root, int x) {
        if (root == null) {
            return 0;
        }
        x = x << 1 | root.val;
        if (root.left == root.right) {
            return x;
        }
        return dfs(root.left, x) + dfs(root.right, x);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1022_Sum_of_Root_To_Leaf_Binary_Numbers _tcSol = new Solution1022_Sum_of_Root_To_Leaf_Binary_Numbers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,0,1,0,1,0,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 0, 1, 0, 1, 0, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumRootToLeaf(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "22");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumRootToLeaf(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
