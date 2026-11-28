package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Map;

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


class Solution1973_Count_Nodes_Equal_to_Sum_of_Descendants_2 {
    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public int equalToDescendants(TreeNode root) {
        int ans = 0;
        Map<TreeNode, Long> sub = new IdentityHashMap<>();
        Deque<Frame> stk = new ArrayDeque<>();
        if (root != null) {
            stk.push(new Frame(root, 0));
        }
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            if (cur.state == 0) {
                stk.push(new Frame(node, 1));
                if (node.right != null) {
                    stk.push(new Frame(node.right, 0));
                }
                if (node.left != null) {
                    stk.push(new Frame(node.left, 0));
                }
                continue;
            }
            long l = node.left == null ? 0 : sub.get(node.left);
            long r = node.right == null ? 0 : sub.get(node.right);
            if (l + r == node.val) {
                ++ans;
            }
            sub.put(node, node.val + l + r);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1973_Count_Nodes_Equal_to_Sum_of_Descendants_2 _tcSol = new Solution1973_Count_Nodes_Equal_to_Sum_of_Descendants_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [10,3,4,2,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{10, 3, 4, 2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.equalToDescendants(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,3,null,2,null]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 3, null, 2, null});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.equalToDescendants(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
