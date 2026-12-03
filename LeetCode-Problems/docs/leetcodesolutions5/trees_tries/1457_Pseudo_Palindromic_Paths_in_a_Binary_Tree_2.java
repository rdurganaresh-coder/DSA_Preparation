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
import util.*;

class Solution1457_Pseudo_Palindromic_Paths_in_a_Binary_Tree_2 {
    public int pseudoPalindromicPaths(TreeNode root) {
        int ans = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> masks = new ArrayDeque<>();
        if (root != null) {
            nodes.push(root);
            masks.push(0);
        }
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int mask = masks.pop() ^ (1 << node.val);
            if (node.left == null && node.right == null) {
                if ((mask & (mask - 1)) == 0) {
                    ++ans;
                }
            } else {
                if (node.right != null) {
                    nodes.push(node.right);
                    masks.push(mask);
                }
                if (node.left != null) {
                    nodes.push(node.left);
                    masks.push(mask);
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1457_Pseudo_Palindromic_Paths_in_a_Binary_Tree_2 _tcSol = new Solution1457_Pseudo_Palindromic_Paths_in_a_Binary_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [2,3,1,3,1,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 3, 1, 3, 1, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pseudoPalindromicPaths(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,1,1,1,3,null,null,null,null,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 1, 1, 1, 3, null, null, null, null, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pseudoPalindromicPaths(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [9]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{9});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pseudoPalindromicPaths(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
