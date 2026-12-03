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

class Solution0404_Sum_of_Left_Leaves {
    public int sumOfLeftLeaves(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int ans = sumOfLeftLeaves(root.right);
        if (root.left != null) {
            if (root.left.left == root.left.right) {
                ans += root.left.val;
            } else {
                ans += sumOfLeftLeaves(root.left);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0404_Sum_of_Left_Leaves _tcSol = new Solution0404_Sum_of_Left_Leaves();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,9,20,null,null,15,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 9, 20, null, null, 15, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfLeftLeaves(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "24");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfLeftLeaves(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}