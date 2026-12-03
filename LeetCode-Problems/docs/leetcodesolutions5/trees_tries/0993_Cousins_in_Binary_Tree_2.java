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

class Solution0993_Cousins_in_Binary_Tree_2 {
    private int x, y;
    private int d1, d2;
    private TreeNode p1, p2;

    public boolean isCousins(TreeNode root, int x, int y) {
        this.x = x;
        this.y = y;
        dfs(root, null, 0);
        return p1 != p2 && d1 == d2;
    }

    private void dfs(TreeNode root, TreeNode parent, int depth) {
        if (root == null) {
            return;
        }
        if (root.val == x) {
            d1 = depth;
            p1 = parent;
        } else if (root.val == y) {
            d2 = depth;
            p2 = parent;
        }
        dfs(root.left, root, depth + 1);
        dfs(root.right, root, depth + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0993_Cousins_in_Binary_Tree_2 _tcSol = new Solution0993_Cousins_in_Binary_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4], x = 4, y = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4});
            int x = 4;
            int y = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isCousins(root, x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3,null,4,null,5], x = 5, y = 4");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, null, 4, null, 5});
            int x = 5;
            int y = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isCousins(root, x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,3,null,4], x = 2, y = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, null, 4});
            int x = 2;
            int y = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isCousins(root, x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}