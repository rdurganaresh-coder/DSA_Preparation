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

class Solution0637_Average_of_Levels_in_Binary_Tree {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int n = q.size();
            long s = 0;
            for (int i = 0; i < n; ++i) {
                root = q.pollFirst();
                s += root.val;
                if (root.left != null) {
                    q.offer(root.left);
                }
                if (root.right != null) {
                    q.offer(root.right);
                }
            }
            ans.add(s * 1.0 / n);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0637_Average_of_Levels_in_Binary_Tree _tcSol = new Solution0637_Average_of_Levels_in_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,9,20,null,null,15,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 9, 20, null, null, 15, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.averageOfLevels(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3.00000,14.50000,11.00000]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,9,20,15,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 9, 20, 15, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.averageOfLevels(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3.00000,14.50000,11.00000]");
        System.out.println();
    }
}