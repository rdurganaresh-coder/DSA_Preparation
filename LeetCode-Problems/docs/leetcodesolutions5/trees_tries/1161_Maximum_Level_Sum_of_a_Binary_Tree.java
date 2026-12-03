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

class Solution1161_Maximum_Level_Sum_of_a_Binary_Tree {
    public int maxLevelSum(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int mx = Integer.MIN_VALUE;
        int i = 0;
        int ans = 0;
        while (!q.isEmpty()) {
            ++i;
            int s = 0;
            for (int n = q.size(); n > 0; --n) {
                TreeNode node = q.pollFirst();
                s += node.val;
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
            if (mx < s) {
                mx = s;
                ans = i;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1161_Maximum_Level_Sum_of_a_Binary_Tree _tcSol = new Solution1161_Maximum_Level_Sum_of_a_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,7,0,7,-8,null,null]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 7, 0, 7, -8, null, null});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxLevelSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [989,null,10250,98693,-89388,null,null,null,-32127]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{989, null, 10250, 98693, -89388, null, null, null, -32127});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxLevelSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}