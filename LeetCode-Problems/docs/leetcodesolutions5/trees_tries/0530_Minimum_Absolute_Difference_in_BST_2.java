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

class Solution0530_Minimum_Absolute_Difference_in_BST_2 {
    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public int getMinimumDifference(TreeNode root) {
        final int inf = 1 << 30;
        int ans = inf;
        int pre = -inf;
        if (root == null) {
            return ans;
        }
        Deque<Frame> stk = new ArrayDeque<>();
        stk.push(new Frame(root, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            if (cur.state == 0) {
                stk.push(new Frame(node, 1));
                if (node.left != null) {
                    stk.push(new Frame(node.left, 0));
                }
                continue;
            }
            ans = Math.min(ans, node.val - pre);
            pre = node.val;
            if (node.right != null) {
                stk.push(new Frame(node.right, 0));
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0530_Minimum_Absolute_Difference_in_BST_2 _tcSol = new Solution0530_Minimum_Absolute_Difference_in_BST_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,6,1,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 6, 1, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMinimumDifference(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,0,48,null,null,12,49]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 0, 48, null, null, 12, 49});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMinimumDifference(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
