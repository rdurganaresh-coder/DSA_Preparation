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

class Solution0106_Construct_Binary_Tree_from_Inorder_and_Postorder_Traversal {
    private Map<Integer, Integer> d = new HashMap<>();
    private int[] postorder;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.postorder = postorder;
        int n = inorder.length;
        for (int i = 0; i < n; ++i) {
            d.put(inorder[i], i);
        }
        return dfs(0, 0, n);
    }

    private TreeNode dfs(int i, int j, int n) {
        if (n <= 0) {
            return null;
        }
        int v = postorder[j + n - 1];
        int k = d.get(v);
        TreeNode l = dfs(i, j, k - i);
        TreeNode r = dfs(k + 1, j + k - i, n - k + i - 1);
        return new TreeNode(v, l, r);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0106_Construct_Binary_Tree_from_Inorder_and_Postorder_Traversal _tcSol = new Solution0106_Construct_Binary_Tree_from_Inorder_and_Postorder_Traversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]");
        try {
            int[] inorder = new int[]{9, 3, 15, 20, 7};
            int[] postorder = new int[]{9, 15, 7, 20, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.buildTree(inorder, postorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,9,20,null,null,15,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "inorder = [-1], postorder = [-1]");
        try {
            int[] inorder = new int[]{-1};
            int[] postorder = new int[]{-1};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.buildTree(inorder, postorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1]");
        System.out.println();
    }
}