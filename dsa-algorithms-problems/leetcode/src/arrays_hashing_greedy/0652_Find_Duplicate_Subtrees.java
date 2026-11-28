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


class Solution0652_Find_Duplicate_Subtrees {
    private Map<String, Integer> counter;
    private List<TreeNode> ans;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        counter = new HashMap<>();
        ans = new ArrayList<>();
        dfs(root);
        return ans;
    }

    private String dfs(TreeNode root) {
        if (root == null) {
            return "#";
        }
        String v = root.val + "," + dfs(root.left) + "," + dfs(root.right);
        counter.put(v, counter.getOrDefault(v, 0) + 1);
        if (counter.get(v) == 2) {
            ans.add(root);
        }
        return v;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0652_Find_Duplicate_Subtrees _tcSol = new Solution0652_Find_Duplicate_Subtrees();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4,null,2,4,null,null,4]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, null, 2, 4, null, null, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show((_tcSol.findDuplicateSubtrees(root)).stream().map(x -> LeetCodeUtils.treeStr(x)).collect(java.util.stream.Collectors.toList())));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[2,4],[4]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,1,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 1, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show((_tcSol.findDuplicateSubtrees(root)).stream().map(x -> LeetCodeUtils.treeStr(x)).collect(java.util.stream.Collectors.toList())));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1]]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [2,2,2,3,null,3,null]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 2, 2, 3, null, 3, null});
            System.out.println("  Output  : " + LeetCodeUtils.show((_tcSol.findDuplicateSubtrees(root)).stream().map(x -> LeetCodeUtils.treeStr(x)).collect(java.util.stream.Collectors.toList())));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[2,3],[3]]");
        System.out.println();
    }
}