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

class Solution2458_Height_of_Binary_Tree_After_Subtree_Removal_Queries {
    private Map<TreeNode, Integer> d = new HashMap<>();
    private int[] res;

    public int[] treeQueries(TreeNode root, int[] queries) {
        f(root);
        res = new int[d.size() + 1];
        d.put(null, 0);
        dfs(root, -1, 0);
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            ans[i] = res[queries[i]];
        }
        return ans;
    }

    private void dfs(TreeNode root, int depth, int rest) {
        if (root == null) {
            return;
        }
        ++depth;
        res[root.val] = rest;
        dfs(root.left, depth, Math.max(rest, depth + d.get(root.right)));
        dfs(root.right, depth, Math.max(rest, depth + d.get(root.left)));
    }

    private int f(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = f(root.left), r = f(root.right);
        d.put(root, 1 + Math.max(l, r));
        return d.get(root);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2458_Height_of_Binary_Tree_After_Subtree_Removal_Queries _tcSol = new Solution2458_Height_of_Binary_Tree_After_Subtree_Removal_Queries();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,3,4,2,null,6,5,null,null,null,null,null,7], queries = [4]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 4, 2, null, 6, 5, null, null, null, null, null, 7});
            int[] queries = new int[]{4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.treeQueries(root, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,8,9,2,1,3,7,4,6], queries = [3,2,4,8]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 8, 9, 2, 1, 3, 7, 4, 6});
            int[] queries = new int[]{3, 2, 4, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.treeQueries(root, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,3,2]");
        System.out.println();
    }
}