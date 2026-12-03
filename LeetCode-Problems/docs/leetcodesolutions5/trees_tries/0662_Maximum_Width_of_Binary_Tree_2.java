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

class Solution0662_Maximum_Width_of_Binary_Tree_2 {
    private int ans = 1;
    private List<Integer> t = new ArrayList<>();

    public int widthOfBinaryTree(TreeNode root) {
        dfs(root, 0, 1);
        return ans;
    }

    private void dfs(TreeNode root, int depth, int i) {
        if (root == null) {
            return;
        }
        if (t.size() == depth) {
            t.add(i);
        } else {
            ans = Math.max(ans, i - t.get(depth) + 1);
        }
        dfs(root.left, depth + 1, i << 1);
        dfs(root.right, depth + 1, i << 1 | 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0662_Maximum_Width_of_Binary_Tree_2 _tcSol = new Solution0662_Maximum_Width_of_Binary_Tree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,3,2,5,3,null,9]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 5, 3, null, 9});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.widthOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,3,2,5,null,null,9,6,null,7]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 5, null, null, 9, 6, null, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.widthOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,3,2,5]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.widthOfBinaryTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}