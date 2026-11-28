package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.TreeNode;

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


class Solution1120_Maximum_Average_Subtree {
    private double ans;

    public double maximumAverageSubtree(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[2];
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        int s = root.val + l[0] + r[0];
        int n = 1 + l[1] + r[1];
        ans = Math.max(ans, s * 1.0 / n);
        return new int[] {s, n};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1120_Maximum_Average_Subtree _tcSol = new Solution1120_Maximum_Average_Subtree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,6,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 6, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumAverageSubtree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6.00000");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumAverageSubtree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1.00000");
        System.out.println();
    }
}