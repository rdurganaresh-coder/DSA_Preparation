package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.TreeNode;

import java.util.ArrayList;
import java.util.List;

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


class Solution1110_Delete_Nodes_And_Return_Forest {
    private boolean[] s = new boolean[1001];
    private List<TreeNode> ans = new ArrayList<>();

    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        for (int x : to_delete) {
            s[x] = true;
        }
        if (dfs(root) != null) {
            ans.add(root);
        }
        return ans;
    }

    private TreeNode dfs(TreeNode root) {
        if (root == null) {
            return null;
        }
        root.left = dfs(root.left);
        root.right = dfs(root.right);
        if (!s[root.val]) {
            return root;
        }
        if (root.left != null) {
            ans.add(root.left);
        }
        if (root.right != null) {
            ans.add(root.right);
        }
        return null;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1110_Delete_Nodes_And_Return_Forest _tcSol = new Solution1110_Delete_Nodes_And_Return_Forest();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4,5,6,7], to_delete = [3,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, 6, 7});
            int[] to_delete = new int[]{3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show((_tcSol.delNodes(root, to_delete)).stream().map(x -> LeetCodeUtils.treeStr(x)).collect(java.util.stream.Collectors.toList())));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,2,null,4],[6],[7]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,4,null,3], to_delete = [3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 4, null, 3});
            int[] to_delete = new int[]{3};
            System.out.println("  Output  : " + LeetCodeUtils.show((_tcSol.delNodes(root, to_delete)).stream().map(x -> LeetCodeUtils.treeStr(x)).collect(java.util.stream.Collectors.toList())));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,2,4]]");
        System.out.println();
    }
}