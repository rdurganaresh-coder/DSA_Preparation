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

class Solution2313_Minimum_Flips_in_Binary_Tree_to_Get_Result {
    public int minimumFlips(TreeNode root, boolean result) {
        return dfs(root)[result ? 1 : 0];
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[] {1 << 30, 1 << 30};
        }
        int x = root.val;
        if (x < 2) {
            return new int[] {x, x ^ 1};
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        int a = 0, b = 0;
        if (x == 2) {
            a = l[0] + r[0];
            b = Math.min(l[0] + r[1], Math.min(l[1] + r[0], l[1] + r[1]));
        } else if (x == 3) {
            a = Math.min(l[0] + r[0], Math.min(l[0] + r[1], l[1] + r[0]));
            b = l[1] + r[1];
        } else if (x == 4) {
            a = Math.min(l[0] + r[0], l[1] + r[1]);
            b = Math.min(l[0] + r[1], l[1] + r[0]);
        } else {
            a = Math.min(l[1], r[1]);
            b = Math.min(l[0], r[0]);
        }
        return new int[] {a, b};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2313_Minimum_Flips_in_Binary_Tree_to_Get_Result _tcSol = new Solution2313_Minimum_Flips_in_Binary_Tree_to_Get_Result();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,5,4,2,null,1,1,1,0], result = true");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 5, 4, 2, null, 1, 1, 1, 0});
            boolean result = true;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumFlips(root, result)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0], result = false");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0});
            boolean result = false;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumFlips(root, result)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}