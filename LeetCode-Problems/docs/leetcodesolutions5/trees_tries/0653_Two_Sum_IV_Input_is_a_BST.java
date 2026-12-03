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

class Solution0653_Two_Sum_IV_Input_is_a_BST {
    private Set<Integer> vis = new HashSet<>();
    private int k;

    public boolean findTarget(TreeNode root, int k) {
        this.k = k;
        return dfs(root);
    }

    private boolean dfs(TreeNode root) {
        if (root == null) {
            return false;
        }
        if (vis.contains(k - root.val)) {
            return true;
        }
        vis.add(root.val);
        return dfs(root.left) || dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0653_Two_Sum_IV_Input_is_a_BST _tcSol = new Solution0653_Two_Sum_IV_Input_is_a_BST();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,7], k = 9");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, 7});
            int k = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTarget(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,7], k = 28");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, 7});
            int k = 28;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTarget(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}