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

class Solution1602_Find_Nearest_Right_Node_in_Binary_Tree {
    public TreeNode findNearestRightNode(TreeNode root, TreeNode u) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            for (int i = q.size(); i > 0; --i) {
                root = q.pollFirst();
                if (root == u) {
                    return i > 1 ? q.peekFirst() : null;
                }
                if (root.left != null) {
                    q.offer(root.left);
                }
                if (root.right != null) {
                    q.offer(root.right);
                }
            }
        }
        return null;
    }

    // ===== Generated test cases (fallback runner: unsupported types (TreeNode findNearestRightNode(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1602_Find_Nearest_Right_Node_in_Binary_Tree (unsupported types (TreeNode findNearestRightNode(...)))");
        try {
            Solution1602_Find_Nearest_Right_Node_in_Binary_Tree _tcSol = new Solution1602_Find_Nearest_Right_Node_in_Binary_Tree();
            Object _res = _tcSol.findNearestRightNode(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}