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

class Solution2476_Closest_Nodes_Queries_in_a_Binary_Search_Tree {
    private List<Integer> nums = new ArrayList<>();

    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        dfs(root);
        List<List<Integer>> ans = new ArrayList<>();
        for (int x : queries) {
            int i = Collections.binarySearch(nums, x + 1);
            int j = Collections.binarySearch(nums, x);
            i = i < 0 ? -i - 2 : i - 1;
            j = j < 0 ? -j - 1 : j;
            int mi = i >= 0 && i < nums.size() ? nums.get(i) : -1;
            int mx = j >= 0 && j < nums.size() ? nums.get(j) : -1;
            ans.add(List.of(mi, mx));
        }
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        nums.add(root.val);
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2476_Closest_Nodes_Queries_in_a_Binary_Search_Tree _tcSol = new Solution2476_Closest_Nodes_Queries_in_a_Binary_Search_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [6,2,13,1,4,9,15,null,null,null,null,null,null,14], queries = [2,5,16]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{6, 2, 13, 1, 4, 9, 15, null, null, null, null, null, null, 14});
            List<Integer> queries = LeetCodeUtils.list(2, 5, 16);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestNodes(root, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[2,2],[4,6],[15,-1]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [4,null,9], queries = [3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, null, 9});
            List<Integer> queries = LeetCodeUtils.list(3);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestNodes(root, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[-1,4]]");
        System.out.println();
    }
}