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

class Solution0653_Two_Sum_IV_Input_is_a_BST_3 {
    public boolean findTarget(TreeNode root, int k) {
        Set<Integer> vis = new HashSet<>();
        Deque<TreeNode> stk = new ArrayDeque<>();
        if (root != null) {
            stk.push(root);
        }
        while (!stk.isEmpty()) {
            TreeNode node = stk.pop();
            if (vis.contains(k - node.val)) {
                return true;
            }
            vis.add(node.val);
            if (node.right != null) {
                stk.push(node.right);
            }
            if (node.left != null) {
                stk.push(node.left);
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0653_Two_Sum_IV_Input_is_a_BST_3 _tcSol = new Solution0653_Two_Sum_IV_Input_is_a_BST_3();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,7], k = 9");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, 7});
            int k = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTarget(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,7], k = 28");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, 7});
            int k = 28;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTarget(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
