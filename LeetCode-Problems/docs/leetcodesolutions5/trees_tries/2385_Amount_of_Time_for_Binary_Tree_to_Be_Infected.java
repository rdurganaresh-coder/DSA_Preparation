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

class Solution2385_Amount_of_Time_for_Binary_Tree_to_Be_Infected {
    private Map<Integer, List<Integer>> g = new HashMap<>();

    public int amountOfTime(TreeNode root, int start) {
        dfs(root, null);
        return dfs2(start, -1);
    }

    private void dfs(TreeNode node, TreeNode fa) {
        if (node == null) {
            return;
        }
        if (fa != null) {
            g.computeIfAbsent(node.val, k -> new ArrayList<>()).add(fa.val);
            g.computeIfAbsent(fa.val, k -> new ArrayList<>()).add(node.val);
        }
        dfs(node.left, node);
        dfs(node.right, node);
    }

    private int dfs2(int node, int fa) {
        int ans = 0;
        for (int nxt : g.getOrDefault(node, List.of())) {
            if (nxt != fa) {
                ans = Math.max(ans, 1 + dfs2(nxt, node));
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2385_Amount_of_Time_for_Binary_Tree_to_Be_Infected _tcSol = new Solution2385_Amount_of_Time_for_Binary_Tree_to_Be_Infected();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,5,3,null,4,10,6,9,2], start = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 5, 3, null, 4, 10, 6, 9, 2});
            int start = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.amountOfTime(root, start)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1], start = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            int start = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.amountOfTime(root, start)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}