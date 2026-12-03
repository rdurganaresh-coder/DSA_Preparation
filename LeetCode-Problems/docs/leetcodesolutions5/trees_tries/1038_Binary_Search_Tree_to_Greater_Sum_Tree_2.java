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

class Solution1038_Binary_Search_Tree_to_Greater_Sum_Tree_2 {
    public TreeNode bstToGst(TreeNode root) {
        int s = 0;
        TreeNode node = root;
        while (root != null) {
            if (root.right == null) {
                s += root.val;
                root.val = s;
                root = root.left;
            } else {
                TreeNode next = root.right;
                while (next.left != null && next.left != root) {
                    next = next.left;
                }
                if (next.left == null) {
                    next.left = root;
                    root = root.right;
                } else {
                    s += root.val;
                    root.val = s;
                    next.left = null;
                    root = root.left;
                }
            }
        }
        return node;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1038_Binary_Search_Tree_to_Greater_Sum_Tree_2 _tcSol = new Solution1038_Binary_Search_Tree_to_Greater_Sum_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.bstToGst(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [0,null,1]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, null, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.bstToGst(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,1]");
        System.out.println();
    }
}