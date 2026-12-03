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

class Solution1008_Construct_Binary_Search_Tree_from_Preorder_Traversal {
    private int[] preorder;

    public TreeNode bstFromPreorder(int[] preorder) {
        this.preorder = preorder;
        return dfs(0, preorder.length - 1);
    }

    private TreeNode dfs(int i, int j) {
        if (i > j) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[i]);
        int l = i + 1, r = j + 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (preorder[mid] > preorder[i]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        root.left = dfs(i + 1, l - 1);
        root.right = dfs(l, j);
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1008_Construct_Binary_Search_Tree_from_Preorder_Traversal _tcSol = new Solution1008_Construct_Binary_Search_Tree_from_Preorder_Traversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "preorder = [8,5,1,7,10,12]");
        try {
            int[] preorder = new int[]{8, 5, 1, 7, 10, 12};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.bstFromPreorder(preorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[8,5,10,1,7,null,12]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "preorder = [1,3]");
        try {
            int[] preorder = new int[]{1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.bstFromPreorder(preorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,3]");
        System.out.println();
    }
}
