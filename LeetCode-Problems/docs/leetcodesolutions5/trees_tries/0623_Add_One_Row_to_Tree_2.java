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

class Solution0623_Add_One_Row_to_Tree_2 {
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if (depth == 1) {
            return new TreeNode(val, root, null);
        }
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int i = 0;
        while (!q.isEmpty()) {
            ++i;
            for (int k = q.size(); k > 0; --k) {
                TreeNode node = q.pollFirst();
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
                if (i == depth - 1) {
                    node.left = new TreeNode(val, node.left, null);
                    node.right = new TreeNode(val, null, node.right);
                }
            }
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0623_Add_One_Row_to_Tree_2 _tcSol = new Solution0623_Add_One_Row_to_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,6,3,1,5], val = 1, depth = 2");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 6, 3, 1, 5});
            int val = 1;
            int depth = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.addOneRow(root, val, depth))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,1,1,2,null,null,6,3,1,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [4,2,null,3,1], val = 1, depth = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, null, 3, 1});
            int val = 1;
            int depth = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.addOneRow(root, val, depth))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,null,1,1,3,null,null,1]");
        System.out.println();
    }
}