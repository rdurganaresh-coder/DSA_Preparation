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

class Solution0501_Find_Mode_in_Binary_Search_Tree {
    private int mx;
    private int cnt;
    private TreeNode prev;
    private List<Integer> res;

    public int[] findMode(TreeNode root) {
        res = new ArrayList<>();
        dfs(root);
        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); ++i) {
            ans[i] = res.get(i);
        }
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        cnt = prev != null && prev.val == root.val ? cnt + 1 : 1;
        if (cnt > mx) {
            res = new ArrayList<>(Arrays.asList(root.val));
            mx = cnt;
        } else if (cnt == mx) {
            res.add(root.val);
        }
        prev = root;
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0501_Find_Mode_in_Binary_Search_Tree _tcSol = new Solution0501_Find_Mode_in_Binary_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,2,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 2, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMode(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMode(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0]");
        System.out.println();
    }
}