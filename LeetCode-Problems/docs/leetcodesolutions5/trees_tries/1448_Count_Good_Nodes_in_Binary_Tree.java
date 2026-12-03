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

class Solution1448_Count_Good_Nodes_in_Binary_Tree {
    private int ans = 0;

    public int goodNodes(TreeNode root) {
        dfs(root, -100000);
        return ans;
    }

    private void dfs(TreeNode root, int mx) {
        if (root == null) {
            return;
        }
        if (mx <= root.val) {
            ++ans;
            mx = root.val;
        }
        dfs(root.left, mx);
        dfs(root.right, mx);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1448_Count_Good_Nodes_in_Binary_Tree _tcSol = new Solution1448_Count_Good_Nodes_in_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,1,4,3,null,1,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 1, 4, 3, null, 1, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.goodNodes(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,3,null,4,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 3, null, 4, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.goodNodes(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.goodNodes(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
