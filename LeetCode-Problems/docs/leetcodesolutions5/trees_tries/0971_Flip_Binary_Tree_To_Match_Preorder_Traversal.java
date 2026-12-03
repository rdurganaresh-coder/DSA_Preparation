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

class Solution0971_Flip_Binary_Tree_To_Match_Preorder_Traversal {
    private int i;
    private boolean ok;
    private int[] voyage;
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> flipMatchVoyage(TreeNode root, int[] voyage) {
        this.voyage = voyage;
        ok = true;
        dfs(root);
        return ok ? ans : List.of(-1);
    }

    private void dfs(TreeNode root) {
        if (root == null || !ok) {
            return;
        }
        if (root.val != voyage[i]) {
            ok = false;
            return;
        }
        ++i;
        if (root.left == null || root.left.val == voyage[i]) {
            dfs(root.left);
            dfs(root.right);
        } else {
            ans.add(root.val);
            dfs(root.right);
            dfs(root.left);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0971_Flip_Binary_Tree_To_Match_Preorder_Traversal _tcSol = new Solution0971_Flip_Binary_Tree_To_Match_Preorder_Traversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2], voyage = [2,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2});
            int[] voyage = new int[]{2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipMatchVoyage(root, voyage)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3], voyage = [1,3,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            int[] voyage = new int[]{1, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipMatchVoyage(root, voyage)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,3], voyage = [1,2,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            int[] voyage = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipMatchVoyage(root, voyage)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}