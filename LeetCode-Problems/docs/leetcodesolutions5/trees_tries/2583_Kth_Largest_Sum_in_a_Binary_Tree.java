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

class Solution2583_Kth_Largest_Sum_in_a_Binary_Tree {
    public long kthLargestLevelSum(TreeNode root, int k) {
        List<Long> arr = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            long t = 0;
            for (int n = q.size(); n > 0; --n) {
                root = q.pollFirst();
                t += root.val;
                if (root.left != null) {
                    q.offer(root.left);
                }
                if (root.right != null) {
                    q.offer(root.right);
                }
            }
            arr.add(t);
        }
        if (arr.size() < k) {
            return -1;
        }
        Collections.sort(arr, Collections.reverseOrder());
        return arr.get(k - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2583_Kth_Largest_Sum_in_a_Binary_Tree _tcSol = new Solution2583_Kth_Largest_Sum_in_a_Binary_Tree();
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