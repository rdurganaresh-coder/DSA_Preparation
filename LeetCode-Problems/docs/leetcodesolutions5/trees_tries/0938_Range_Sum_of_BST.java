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

class Solution0938_Range_Sum_of_BST {
    public int rangeSumBST(TreeNode root, int low, int high) {
        return dfs(root, low, high);
    }

    private int dfs(TreeNode root, int low, int high) {
        if (root == null) {
            return 0;
        }
        int x = root.val;
        int ans = low <= x && x <= high ? x : 0;
        if (x > low) {
            ans += dfs(root.left, low, high);
        }
        if (x < high) {
            ans += dfs(root.right, low, high);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0938_Range_Sum_of_BST _tcSol = new Solution0938_Range_Sum_of_BST();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [10,5,15,3,7,null,18], low = 7, high = 15");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{10, 5, 15, 3, 7, null, 18});
            int low = 7;
            int high = 15;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rangeSumBST(root, low, high)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "32");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{10, 5, 15, 3, 7, 13, 18, 1, null, 6});
            int low = 6;
            int high = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rangeSumBST(root, low, high)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "23");
        System.out.println();
    }
}