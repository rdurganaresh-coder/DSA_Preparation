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

class Solution3157_Find_the_Level_of_Tree_with_Minimum_Sum {
    public int minimumLevel(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int ans = 0;
        long s = Long.MAX_VALUE;
        for (int level = 1; !q.isEmpty(); ++level) {
            long t = 0;
            for (int m = q.size(); m > 0; --m) {
                TreeNode node = q.poll();
                t += node.val;
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
            if (s > t) {
                s = t;
                ans = level;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3157_Find_the_Level_of_Tree_with_Minimum_Sum _tcSol = new Solution3157_Find_the_Level_of_Tree_with_Minimum_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [50,6,2,30,80,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{50, 6, 2, 30, 80, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLevel(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [36,17,10,null,null,24]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{36, 17, 10, null, null, 24});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLevel(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [5,null,5,null,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, null, 5, null, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLevel(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}