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

class Solution0272_Closest_Binary_Search_Tree_Value_II {

    private List<Integer> ans;
    private double target;
    private int k;

    public List<Integer> closestKValues(TreeNode root, double target, int k) {
        ans = new LinkedList<>();
        this.target = target;
        this.k = k;
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        if (ans.size() < k) {
            ans.add(root.val);
        } else {
            if (Math.abs(root.val - target) >= Math.abs(ans.get(0) - target)) {
                return;
            }
            ans.remove(0);
            ans.add(root.val);
        }
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0272_Closest_Binary_Search_Tree_Value_II _tcSol = new Solution0272_Closest_Binary_Search_Tree_Value_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,5,1,3], target = 3.714286, k = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 5, 1, 3});
            double target = 3.714286;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestKValues(root, target, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1], target = 0.000000, k = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            double target = 0.0;
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestKValues(root, target, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();
    }
}