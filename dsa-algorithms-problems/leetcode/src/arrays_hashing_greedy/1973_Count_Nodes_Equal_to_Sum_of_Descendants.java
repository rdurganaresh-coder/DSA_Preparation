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


class Solution1973_Count_Nodes_Equal_to_Sum_of_Descendants {
    private int ans;

    public int equalToDescendants(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = dfs(root.left);
        int r = dfs(root.right);
        if (l + r == root.val) {
            ++ans;
        }
        return root.val + l + r;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1973_Count_Nodes_Equal_to_Sum_of_Descendants _tcSol = new Solution1973_Count_Nodes_Equal_to_Sum_of_Descendants();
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
