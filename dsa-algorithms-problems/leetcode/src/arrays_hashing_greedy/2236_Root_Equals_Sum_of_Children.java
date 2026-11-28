package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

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


class Solution2236_Root_Equals_Sum_of_Children {
    public boolean checkTree(TreeNode root) {
        return root.val == root.left.val + root.right.val;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2236_Root_Equals_Sum_of_Children _tcSol = new Solution2236_Root_Equals_Sum_of_Children();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [10,4,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{10, 4, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,3,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}