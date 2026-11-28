package arrays_hashing_greedy;

import util.LeetCodeUtils;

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


class Solution1469_Find_All_The_Lonely_Nodes {
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> getLonelyNodes(TreeNode root) {
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null || (root.left == root.right)) {
            return;
        }
        if (root.left == null) {
            ans.add(root.right.val);
        }
        if (root.right == null) {
            ans.add(root.left.val);
        }
        dfs(root.left);
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1469_Find_All_The_Lonely_Nodes _tcSol = new Solution1469_Find_All_The_Lonely_Nodes();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,null,4]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, null, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getLonelyNodes(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [7,1,4,6,null,5,3,null,null,null,null,null,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{7, 1, 4, 6, null, 5, 3, null, null, null, null, null, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getLonelyNodes(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[6,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [11,99,88,77,null,null,66,55,null,null,44,33,null,null,22]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{11, 99, 88, 77, null, null, 66, 55, null, null, 44, 33, null, null, 22});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getLonelyNodes(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[77,55,33,66,44,22]");
        System.out.println();
    }
}
