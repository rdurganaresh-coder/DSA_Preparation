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

class Solution0662_Maximum_Width_of_Binary_Tree {
    public int widthOfBinaryTree(TreeNode root) {
        Deque<Pair<TreeNode, Integer>> q = new ArrayDeque<>();
        q.offer(new Pair<>(root, 1));
        int ans = 0;
        while (!q.isEmpty()) {
            ans = Math.max(ans, q.peekLast().getValue() - q.peekFirst().getValue() + 1);
            for (int n = q.size(); n > 0; --n) {
                var p = q.pollFirst();
                root = p.getKey();
                int i = p.getValue();
                if (root.left != null) {
                    q.offer(new Pair<>(root.left, i << 1));
                }
                if (root.right != null) {
                    q.offer(new Pair<>(root.right, i << 1 | 1));
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0662_Maximum_Width_of_Binary_Tree _tcSol = new Solution0662_Maximum_Width_of_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,3,2,5,3,null,9]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 5, 3, null, 9});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.widthOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,3,2,5,null,null,9,6,null,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 5, null, null, 9, 6, null, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.widthOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,3,2,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.widthOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}