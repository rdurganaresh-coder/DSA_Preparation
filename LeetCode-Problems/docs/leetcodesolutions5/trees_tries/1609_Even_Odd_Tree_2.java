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

class Solution1609_Even_Odd_Tree_2 {
    private Map<Integer, Integer> d = new HashMap<>();

    public boolean isEvenOddTree(TreeNode root) {
        return dfs(root, 0);
    }

    private boolean dfs(TreeNode root, int i) {
        if (root == null) {
            return true;
        }
        boolean even = i % 2 == 0;
        int prev = d.getOrDefault(i, even ? 0 : 1000001);
        if (even && (root.val % 2 == 0 || prev >= root.val)) {
            return false;
        }
        if (!even && (root.val % 2 == 1 || prev <= root.val)) {
            return false;
        }
        d.put(i, root.val);
        return dfs(root.left, i + 1) && dfs(root.right, i + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1609_Even_Odd_Tree_2 _tcSol = new Solution1609_Even_Odd_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,10,4,3,null,7,9,12,8,6,null,null,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 10, 4, 3, null, 7, 9, 12, 8, 6, null, null, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isEvenOddTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [5,4,2,3,3,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 4, 2, 3, 3, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isEvenOddTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [5,9,1,3,5,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 9, 1, 3, 5, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isEvenOddTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}