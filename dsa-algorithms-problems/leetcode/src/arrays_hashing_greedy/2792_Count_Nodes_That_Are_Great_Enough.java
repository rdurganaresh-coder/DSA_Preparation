package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.TreeNode;

import java.util.Comparator;
import java.util.PriorityQueue;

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


class Solution2792_Count_Nodes_That_Are_Great_Enough {
    private int ans;
    private int k;

    public int countGreatEnoughNodes(TreeNode root, int k) {
        this.k = k;
        dfs(root);
        return ans;
    }

    private PriorityQueue<Integer> dfs(TreeNode root) {
        if (root == null) {
            return new PriorityQueue<>(Comparator.reverseOrder());
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        for (int x : r) {
            l.offer(x);
            if (l.size() > k) {
                l.poll();
            }
        }
        if (l.size() == k && l.peek() < root.val) {
            ++ans;
        }
        l.offer(root.val);
        if (l.size() > k) {
            l.poll();
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2792_Count_Nodes_That_Are_Great_Enough _tcSol = new Solution2792_Count_Nodes_That_Are_Great_Enough();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [7,6,5,4,3,2,1], k = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{7, 6, 5, 4, 3, 2, 1});
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGreatEnoughNodes(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3], k = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGreatEnoughNodes(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [3,2,2], k = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 2, 2});
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGreatEnoughNodes(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}