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

class Solution0230_Kth_Smallest_Element_in_a_BST_2 {
    public int kthSmallest(TreeNode root, int k) {
        BST0230_2 bst = new BST0230_2(root);
        return bst.kthSmallest(k);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0230_Kth_Smallest_Element_in_a_BST_2 _tcSol = new Solution0230_Kth_Smallest_Element_in_a_BST_2();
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

class BST0230_2 {
    private TreeNode root;
    private Map<TreeNode, Integer> cnt = new HashMap<>();

    public BST0230_2(TreeNode root) {
        this.root = root;
        count(root);
    }

    public int kthSmallest(int k) {
        TreeNode node = root;
        while (node != null) {
            int v = node.left == null ? 0 : cnt.get(node.left);
            if (v == k - 1) {
                return node.val;
            }
            if (v < k - 1) {
                node = node.right;
                k -= (v + 1);
            } else {
                node = node.left;
            }
        }
        return 0;
    }

    private int count(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int n = 1 + count(root.left) + count(root.right);
        cnt.put(root, n);
        return n;
    }
}