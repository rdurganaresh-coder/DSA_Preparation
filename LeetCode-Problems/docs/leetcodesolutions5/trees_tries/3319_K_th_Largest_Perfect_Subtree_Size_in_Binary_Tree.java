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

class Solution3319_K_th_Largest_Perfect_Subtree_Size_in_Binary_Tree {
    private List<Integer> nums = new ArrayList<>();

    public int kthLargestPerfectSubtree(TreeNode root, int k) {
        dfs(root);
        if (nums.size() < k) {
            return -1;
        }
        nums.sort(Comparator.reverseOrder());
        return nums.get(k - 1);
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = dfs(root.left);
        int r = dfs(root.right);
        if (l < 0 || l != r) {
            return -1;
        }
        int cnt = l + r + 1;
        nums.add(cnt);
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3319_K_th_Largest_Perfect_Subtree_Size_in_Binary_Tree _tcSol = new Solution3319_K_th_Largest_Perfect_Subtree_Size_in_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,3,6,5,2,5,7,1,8,null,null,6,8], k = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 5, 2, 5, 7, 1, 8, null, null, 6, 8});
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthLargestPerfectSubtree(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3,4,5,6,7], k = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, 6, 7});
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthLargestPerfectSubtree(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,3,null,4], k = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, null, 4});
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthLargestPerfectSubtree(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
