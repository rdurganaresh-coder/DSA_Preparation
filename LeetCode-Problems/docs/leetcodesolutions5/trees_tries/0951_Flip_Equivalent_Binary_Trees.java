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

class Solution0951_Flip_Equivalent_Binary_Trees {
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        return dfs(root1, root2);
    }

    private boolean dfs(TreeNode root1, TreeNode root2) {
        if (root1 == root2 || (root1 == null && root2 == null)) {
            return true;
        }
        if (root1 == null || root2 == null || root1.val != root2.val) {
            return false;
        }
        return (dfs(root1.left, root2.left) && dfs(root1.right, root2.right))
            || (dfs(root1.left, root2.right) && dfs(root1.right, root2.left));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0951_Flip_Equivalent_Binary_Trees _tcSol = new Solution0951_Flip_Equivalent_Binary_Trees();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root1 = [1,2,3,4,5,6,null,null,null,7,8], root2 = [1,3,2,null,6,4,5,null,null,null,null,8,7]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, 6, null, null, null, 7, 8});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{1, 3, 2, null, 6, 4, 5, null, null, null, null, 8, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipEquiv(root1, root2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root1 = [], root2 = []");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipEquiv(root1, root2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root1 = [], root2 = [1]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipEquiv(root1, root2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}