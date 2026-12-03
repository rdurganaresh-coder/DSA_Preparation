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

class Solution0145_Binary_Tree_Postorder_Traversal_3 {
    public List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> ans = new LinkedList<>();
        while (root != null) {
            if (root.right == null) {
                ans.addFirst(root.val);
                root = root.left;
            } else {
                TreeNode next = root.right;
                while (next.left != null && next.left != root) {
                    next = next.left;
                }
                if (next.left == null) {
                    ans.addFirst(root.val);
                    next.left = root;
                    root = root.right;
                } else {
                    next.left = null;
                    root = root.left;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0145_Binary_Tree_Postorder_Traversal_3 _tcSol = new Solution0145_Binary_Tree_Postorder_Traversal_3();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,2,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, null, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.postorderTraversal(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,3,4,5,null,8,null,null,6,7,9]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.postorderTraversal(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,6,7,5,2,9,8,3,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = []");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.postorderTraversal(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 4");
        System.out.println("  Input   : " + "root = [1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.postorderTraversal(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();
    }
}