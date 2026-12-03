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

class Solution0437_Path_Sum_III {
    private Map<Long, Integer> cnt = new HashMap<>();
    private int targetSum;

    public int pathSum(TreeNode root, int targetSum) {
        cnt.put(0L, 1);
        this.targetSum = targetSum;
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, long s) {
        if (node == null) {
            return 0;
        }
        s += node.val;
        int ans = cnt.getOrDefault(s - targetSum, 0);
        cnt.merge(s, 1, Integer::sum);
        ans += dfs(node.left, s);
        ans += dfs(node.right, s);
        cnt.merge(s, -1, Integer::sum);
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0437_Path_Sum_III _tcSol = new Solution0437_Path_Sum_III();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{10, 5, -3, 3, 2, null, 11, 3, -2, null, 1});
            int targetSum = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1});
            int targetSum = 22;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathSum(root, targetSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}