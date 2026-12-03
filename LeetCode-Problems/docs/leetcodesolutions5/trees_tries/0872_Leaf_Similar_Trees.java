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

class Solution0872_Leaf_Similar_Trees {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        dfs(root1, l1);
        dfs(root2, l2);
        return l1.equals(l2);
    }

    private void dfs(TreeNode root, List<Integer> nums) {
        if (root.left == root.right) {
            nums.add(root.val);
            return;
        }
        if (root.left != null) {
            dfs(root.left, nums);
        }
        if (root.right != null) {
            dfs(root.right, nums);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0872_Leaf_Similar_Trees _tcSol = new Solution0872_Leaf_Similar_Trees();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{3, 5, 1, 6, 2, 9, 8, null, null, 7, 4});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{3, 5, 1, 6, 7, 4, 2, null, null, null, null, null, null, 9, 8});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.leafSimilar(root1, root2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root1 = [1,2,3], root2 = [1,3,2]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{1, 3, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.leafSimilar(root1, root2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
