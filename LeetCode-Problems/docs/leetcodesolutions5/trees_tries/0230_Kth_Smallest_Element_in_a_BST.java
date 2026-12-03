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

class Solution0230_Kth_Smallest_Element_in_a_BST {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stk = new ArrayDeque<>();
        while (root != null || !stk.isEmpty()) {
            if (root != null) {
                stk.push(root);
                root = root.left;
            } else {
                root = stk.pop();
                if (--k == 0) {
                    return root.val;
                }
                root = root.right;
            }
        }
        return 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0230_Kth_Smallest_Element_in_a_BST _tcSol = new Solution0230_Kth_Smallest_Element_in_a_BST();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [3,1,4,null,2], k = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{3, 1, 4, null, 2});
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthSmallest(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,3,6,2,4,null,null,1], k = 3");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 3, 6, 2, 4, null, null, 1});
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthSmallest(root, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}