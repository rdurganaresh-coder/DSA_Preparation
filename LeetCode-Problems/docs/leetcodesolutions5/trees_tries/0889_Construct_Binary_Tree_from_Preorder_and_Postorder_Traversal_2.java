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

class Solution0889_Construct_Binary_Tree_from_Preorder_and_Postorder_Traversal_2 {
    private Map<Integer, Integer> pos = new HashMap<>();
    private int[] preorder;

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        this.preorder = preorder;
        for (int i = 0; i < postorder.length; ++i) {
            pos.put(postorder[i], i);
        }
        return dfs(0, 0, preorder.length);
    }

    private TreeNode dfs(int i, int j, int n) {
        if (n <= 0) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[i]);
        if (n == 1) {
            return root;
        }
        int k = pos.get(preorder[i + 1]);
        int m = k - j + 1;
        root.left = dfs(i + 1, j, m);
        root.right = dfs(i + m + 1, k + 1, n - m - 1);
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0889_Construct_Binary_Tree_from_Preorder_and_Postorder_Traversal_2 _tcSol = new Solution0889_Construct_Binary_Tree_from_Preorder_and_Postorder_Traversal_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]");
        try {
            int[] preorder = new int[]{1, 2, 4, 5, 3, 6, 7};
            int[] postorder = new int[]{4, 5, 2, 6, 7, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.constructFromPrePost(preorder, postorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4,5,6,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "preorder = [1], postorder = [1]");
        try {
            int[] preorder = new int[]{1};
            int[] postorder = new int[]{1};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.constructFromPrePost(preorder, postorder))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();
    }
}