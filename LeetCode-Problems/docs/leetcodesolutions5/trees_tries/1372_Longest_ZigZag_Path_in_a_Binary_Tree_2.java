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

class Solution1372_Longest_ZigZag_Path_in_a_Binary_Tree_2 {
    private static class Frame {
        TreeNode node;
        int l;
        int r;

        Frame(TreeNode node, int l, int r) {
            this.node = node;
            this.l = l;
            this.r = r;
        }
    }

    public int longestZigZag(TreeNode root) {
        int ans = 0;
        Deque<Frame> stk = new ArrayDeque<>();
        if (root != null) {
            stk.push(new Frame(root, 0, 0));
        }
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            ans = Math.max(ans, Math.max(cur.l, cur.r));
            if (cur.node.right != null) {
                stk.push(new Frame(cur.node.right, 0, cur.l + 1));
            }
            if (cur.node.left != null) {
                stk.push(new Frame(cur.node.left, cur.r + 1, 0));
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1372_Longest_ZigZag_Path_in_a_Binary_Tree_2 _tcSol = new Solution1372_Longest_ZigZag_Path_in_a_Binary_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,1,1,1,null,null,1,1,null,1,null,null,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestZigZag(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,1,1,null,1,null,null,1,1,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 1, 1, null, 1, null, null, 1, 1, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestZigZag(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestZigZag(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
