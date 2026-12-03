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

class Solution1161_Maximum_Level_Sum_of_a_Binary_Tree_2 {
    private List<Integer> s = new ArrayList<>();

    public int maxLevelSum(TreeNode root) {
        dfs(root, 0);
        int mx = Integer.MIN_VALUE;
        int ans = 0;
        for (int i = 0; i < s.size(); ++i) {
            if (mx < s.get(i)) {
                mx = s.get(i);
                ans = i + 1;
            }
        }
        return ans;
    }

    private void dfs(TreeNode root, int i) {
        if (root == null) {
            return;
        }
        if (i == s.size()) {
            s.add(root.val);
        } else {
            s.set(i, s.get(i) + root.val);
        }
        dfs(root.left, i + 1);
        dfs(root.right, i + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1161_Maximum_Level_Sum_of_a_Binary_Tree_2 _tcSol = new Solution1161_Maximum_Level_Sum_of_a_Binary_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,7,0,7,-8,null,null]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 7, 0, 7, -8, null, null});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxLevelSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [989,null,10250,98693,-89388,null,null,null,-32127]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{989, null, 10250, 98693, -89388, null, null, null, -32127});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxLevelSum(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}