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

class Solution0113_Path_Sum_II {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        dfs(root, targetSum);
        return ans;
    }

    private void dfs(TreeNode root, int s) {
        if (root == null) {
            return;
        }
        s -= root.val;
        t.add(root.val);
        if (root.left == null && root.right == null && s == 0) {
            ans.add(new ArrayList<>(t));
        }
        dfs(root.left, s);
        dfs(root.right, s);
        t.remove(t.size() - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0113_Path_Sum_II _tcSol = new Solution0113_Path_Sum_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1});
            int targetSum = 22;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[5,4,11,2],[5,8,4,5]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3], targetSum = 5");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            int targetSum = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2], targetSum = 0");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2});
            int targetSum = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}