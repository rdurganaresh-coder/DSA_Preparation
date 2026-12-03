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

class Solution0513_Find_Bottom_Left_Tree_Value {
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int ans = 0;
        while (!q.isEmpty()) {
            ans = q.peek().val;
            for (int i = q.size(); i > 0; --i) {
                TreeNode node = q.poll();
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0513_Find_Bottom_Left_Tree_Value _tcSol = new Solution0513_Find_Bottom_Left_Tree_Value();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [2,1,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 1, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBottomLeftValue(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3,4,null,5,6,null,null,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, null, 5, 6, null, null, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBottomLeftValue(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}