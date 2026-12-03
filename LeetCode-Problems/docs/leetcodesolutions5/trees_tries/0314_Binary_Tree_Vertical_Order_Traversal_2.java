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

class Solution0314_Binary_Tree_Vertical_Order_Traversal_2 {
    public List<List<Integer>> verticalOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Deque<Pair<TreeNode, Integer>> q = new ArrayDeque<>();
        q.offer(new Pair<>(root, 0));
        TreeMap<Integer, List<Integer>> d = new TreeMap<>();
        while (!q.isEmpty()) {
            for (int n = q.size(); n > 0; --n) {
                var p = q.pollFirst();
                root = p.getKey();
                int offset = p.getValue();
                d.computeIfAbsent(offset, k -> new ArrayList()).add(root.val);
                if (root.left != null) {
                    q.offer(new Pair<>(root.left, offset - 1));
                }
                if (root.right != null) {
                    q.offer(new Pair<>(root.right, offset + 1));
                }
            }
        }
        return new ArrayList<>(d.values());
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0314_Binary_Tree_Vertical_Order_Traversal_2 _tcSol = new Solution0314_Binary_Tree_Vertical_Order_Traversal_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,9,20,null,null,15,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 9, 20, null, null, 15, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.verticalOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[9],[3,15],[20],[7]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [3,9,8,4,0,1,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 9, 8, 4, 0, 1, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.verticalOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[4],[9],[3,0,1],[8],[7]]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,3,4,10,9,11,null,5,null,null,null,null,null,null,null,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 10, 9, 11, null, 5, null, null, null, null, null, null, null, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.verticalOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[4],[2,5],[1,10,9,6],[3],[11]]");
        System.out.println();
    }
}