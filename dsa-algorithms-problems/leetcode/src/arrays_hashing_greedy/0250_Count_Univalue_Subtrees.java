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


class Solution0250_Count_Univalue_Subtrees {
    private int ans;

    public int countUnivalSubtrees(TreeNode root) {
        dfs(root);
        return ans;
    }

    private boolean dfs(TreeNode root) {
        if (root == null) {
            return true;
        }
        boolean l = dfs(root.left);
        boolean r = dfs(root.right);
        if (!l || !r) {
            return false;
        }
        int a = root.left == null ? root.val : root.left.val;
        int b = root.right == null ? root.val : root.right.val;
        if (a == b && b == root.val) {
            ++ans;
            return true;
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0250_Count_Univalue_Subtrees _tcSol = new Solution0250_Count_Univalue_Subtrees();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,1,5,5,5,null,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 1, 5, 5, 5, null, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countUnivalSubtrees(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = []");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countUnivalSubtrees(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [5,5,5,5,5,null,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 5, 5, 5, 5, null, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countUnivalSubtrees(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}