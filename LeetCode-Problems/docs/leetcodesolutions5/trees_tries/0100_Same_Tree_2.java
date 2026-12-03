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

class Solution0100_Same_Tree_2 {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == q) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        Deque<TreeNode> q1 = new ArrayDeque<>();
        Deque<TreeNode> q2 = new ArrayDeque<>();
        q1.offer(p);
        q2.offer(q);
        while (!q1.isEmpty() && !q2.isEmpty()) {
            p = q1.poll();
            q = q2.poll();
            if (p.val != q.val) {
                return false;
            }
            TreeNode la = p.left, ra = p.right;
            TreeNode lb = q.left, rb = q.right;
            if ((la != null && lb == null) || (lb != null && la == null)) {
                return false;
            }
            if ((ra != null && rb == null) || (rb != null && ra == null)) {
                return false;
            }
            if (la != null) {
                q1.offer(la);
                q2.offer(lb);
            }
            if (ra != null) {
                q1.offer(ra);
                q2.offer(rb);
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0100_Same_Tree_2 _tcSol = new Solution0100_Same_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "p = [1,2,3], q = [1,2,3]");
        try {
            TreeNode p = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            TreeNode q = LeetCodeUtils.tree(new Integer[]{1, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSameTree(p, q)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "p = [1,2], q = [1,null,2]");
        try {
            TreeNode p = LeetCodeUtils.tree(new Integer[]{1, 2});
            TreeNode q = LeetCodeUtils.tree(new Integer[]{1, null, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSameTree(p, q)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "p = [1,2,1], q = [1,1,2]");
        try {
            TreeNode p = LeetCodeUtils.tree(new Integer[]{1, 2, 1});
            TreeNode q = LeetCodeUtils.tree(new Integer[]{1, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isSameTree(p, q)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}