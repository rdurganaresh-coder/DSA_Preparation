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

class Solution0105_Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal {
    private int[] preorder;
    private Map<Integer, Integer> d = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        this.preorder = preorder;
        for (int i = 0; i < n; ++i) {
            d.put(inorder[i], i);
        }
        return dfs(0, 0, n);
    }

    private TreeNode dfs(int i, int j, int n) {
        if (n <= 0) {
            return null;
        }
        int v = preorder[i];
        int k = d.get(v);
        TreeNode l = dfs(i + 1, j, k - j);
        TreeNode r = dfs(i + 1 + k - j, k + 1, n - 1 - (k - j));
        return new TreeNode(v, l, r);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0105_Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal _tcSol = new Solution0105_Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]");
        try {
            int[] preorder = new int[]{3, 9, 20, 15, 7};
            int[] inorder = new int[]{9, 3, 15, 20, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.buildTree(preorder, inorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,9,20,null,null,15,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "preorder = [-1], inorder = [-1]");
        try {
            int[] preorder = new int[]{-1};
            int[] inorder = new int[]{-1};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.buildTree(preorder, inorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1]");
        System.out.println();
    }
}