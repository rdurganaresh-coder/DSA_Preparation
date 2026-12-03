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

class Solution0103_Binary_Tree_Zigzag_Level_Order_Traversal {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        boolean left = true;
        while (!q.isEmpty()) {
            List<Integer> t = new ArrayList<>();
            for (int n = q.size(); n > 0; --n) {
                TreeNode node = q.poll();
                t.add(node.val);
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
            if (!left) {
                Collections.reverse(t);
            }
            ans.add(t);
            left = !left;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0103_Binary_Tree_Zigzag_Level_Order_Traversal _tcSol = new Solution0103_Binary_Tree_Zigzag_Level_Order_Traversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,9,20,null,null,15,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 9, 20, null, null, 15, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.zigzagLevelOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[3],[20,9],[15,7]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.zigzagLevelOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1]]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = []");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.zigzagLevelOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}