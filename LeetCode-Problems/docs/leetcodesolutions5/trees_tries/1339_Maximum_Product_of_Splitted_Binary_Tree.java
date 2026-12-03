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

class Solution1339_Maximum_Product_of_Splitted_Binary_Tree {
    private long ans;
    private long s;

    public int maxProduct(TreeNode root) {
        final int mod = (int) 1e9 + 7;
        s = sum(root);
        dfs(root);
        return (int) (ans % mod);
    }

    private long dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        long t = root.val + dfs(root.left) + dfs(root.right);
        if (t < s) {
            ans = Math.max(ans, t * (s - t));
        }
        return t;
    }

    private long sum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return root.val + sum(root.left) + sum(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1339_Maximum_Product_of_Splitted_Binary_Tree _tcSol = new Solution1339_Maximum_Product_of_Splitted_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4,5,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "110");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,null,2,3,4,null,null,5,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 2, 3, 4, null, null, 5, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "90");
        System.out.println();
    }
}