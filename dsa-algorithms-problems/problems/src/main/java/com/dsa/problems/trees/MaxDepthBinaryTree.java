package com.dsa.problems.trees;

import com.dsa.utils.TreeNode;

public class MaxDepthBinaryTree {
    public int solve(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(solve(root.left), solve(root.right));
    }
}
