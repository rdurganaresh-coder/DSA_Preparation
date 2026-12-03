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

class Solution1302_Deepest_Leaves_Sum_2 {
    int mx;
    int ans;

    public int deepestLeavesSum(TreeNode root) {
        dfs(root, 1);
        return ans;
    }

    private void dfs(TreeNode root, int i) {
        if (root == null) {
            return;
        }
        if (i > mx) {
            mx = i;
            ans = root.val;
        } else if (i == mx) {
            ans += root.val;
        }
        dfs(root.left, i + 1);
        dfs(root.right, i + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1302_Deepest_Leaves_Sum_2 _tcSol = new Solution1302_Deepest_Leaves_Sum_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,2,3,4,5,null,6,7,null,null,null,null,8]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, null, 6, 7, null, null, null, null, 8});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deepestLeavesSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deepestLeavesSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "19");
        System.out.println();
    }
}