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

class Solution2415_Reverse_Odd_Levels_of_Binary_Tree {
    public TreeNode reverseOddLevels(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        for (int i = 0; !q.isEmpty(); ++i) {
            List<TreeNode> t = new ArrayList<>();
            for (int k = q.size(); k > 0; --k) {
                var node = q.poll();
                if (i % 2 == 1) {
                    t.add(node);
                }
                if (node.left != null) {
                    q.offer(node.left);
                    q.offer(node.right);
                }
            }
            for (int l = 0, r = t.size() - 1; l < r; ++l, --r) {
                var x = t.get(l).val;
                t.get(l).val = t.get(r).val;
                t.get(r).val = x;
            }
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2415_Reverse_Odd_Levels_of_Binary_Tree _tcSol = new Solution2415_Reverse_Odd_Levels_of_Binary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [2,3,5,8,13,21,34]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 3, 5, 8, 13, 21, 34});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.reverseOddLevels(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,5,3,8,13,21,34]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [7,13,11]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{7, 13, 11});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.reverseOddLevels(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,11,13]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [0,1,2,0,0,0,0,1,1,1,1,2,2,2,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 1, 2, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.reverseOddLevels(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,2,1,0,0,0,0,2,2,2,2,1,1,1,1]");
        System.out.println();
    }
}