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

class Solution1430_Check_If_a_String_Is_a_Valid_Sequence_from_Root_to_Leaves_Path_in_a_Binary_Tree {
    private int[] arr;

    public boolean isValidSequence(TreeNode root, int[] arr) {
        this.arr = arr;
        return dfs(root, 0);
    }

    private boolean dfs(TreeNode root, int u) {
        if (root == null || root.val != arr[u]) {
            return false;
        }
        if (u == arr.length - 1) {
            return root.left == null && root.right == null;
        }
        return dfs(root.left, u + 1) || dfs(root.right, u + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1430_Check_If_a_String_Is_a_Valid_Sequence_from_Root_to_Leaves_Path_in_a_Binary_Tree _tcSol = new Solution1430_Check_If_a_String_Is_a_Valid_Sequence_from_Root_to_Leaves_Path_in_a_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [0,1,0,0,1,0,null,null,1,0,0], arr = [0,1,0,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 1, 0, 0, 1, 0, null, null, 1, 0, 0});
            int[] arr = new int[]{0, 1, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValidSequence(root, arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0,1,0,0,1,0,null,null,1,0,0], arr = [0,0,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 1, 0, 0, 1, 0, null, null, 1, 0, 0});
            int[] arr = new int[]{0, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValidSequence(root, arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [0,1,0,0,1,0,null,null,1,0,0], arr = [0,1,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 1, 0, 0, 1, 0, null, null, 1, 0, 0});
            int[] arr = new int[]{0, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValidSequence(root, arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}