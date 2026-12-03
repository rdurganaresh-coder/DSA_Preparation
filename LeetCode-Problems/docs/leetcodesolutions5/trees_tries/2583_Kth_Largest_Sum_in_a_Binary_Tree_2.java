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

class Solution2583_Kth_Largest_Sum_in_a_Binary_Tree_2 {
    private List<Long> arr = new ArrayList<>();

    public long kthLargestLevelSum(TreeNode root, int k) {
        dfs(root, 0);
        if (arr.size() < k) {
            return -1;
        }
        Collections.sort(arr, Collections.reverseOrder());
        return arr.get(k - 1);
    }

    private void dfs(TreeNode root, int d) {
        if (root == null) {
            return;
        }
        if (arr.size() <= d) {
            arr.add(0L);
        }
        arr.set(d, arr.get(d) + root.val);
        dfs(root.left, d + 1);
        dfs(root.right, d + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2583_Kth_Largest_Sum_in_a_Binary_Tree_2 _tcSol = new Solution2583_Kth_Largest_Sum_in_a_Binary_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,8,9,2,1,3,7,4,6], k = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 8, 9, 2, 1, 3, 7, 4, 6});
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthLargestLevelSum(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,null,3], k = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, null, 3});
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthLargestLevelSum(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}