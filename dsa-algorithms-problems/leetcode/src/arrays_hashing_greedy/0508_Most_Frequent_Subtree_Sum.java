package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.TreeNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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


class Solution0508_Most_Frequent_Subtree_Sum {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private int mx;

    public int[] findFrequentTreeSum(TreeNode root) {
        dfs(root);
        List<Integer> ans = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            if (e.getValue() == mx) {
                ans.add(e.getKey());
            }
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int s = root.val + dfs(root.left) + dfs(root.right);
        mx = Math.max(mx, cnt.merge(s, 1, Integer::sum));
        return s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0508_Most_Frequent_Subtree_Sum _tcSol = new Solution0508_Most_Frequent_Subtree_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,2,-3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 2, -3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findFrequentTreeSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,-3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,2,-5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 2, -5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findFrequentTreeSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2]");
        System.out.println();
    }
}
