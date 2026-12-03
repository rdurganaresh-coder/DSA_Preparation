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

class Solution0663_Equal_Tree_Partition {
    private List<Integer> seen;

    public boolean checkEqualTree(TreeNode root) {
        seen = new ArrayList<>();
        int s = sum(root);
        if (s % 2 != 0) {
            return false;
        }
        seen.remove(seen.size() - 1);
        return seen.contains(s / 2);
    }

    private int sum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = sum(root.left);
        int r = sum(root.right);
        int s = l + r + root.val;
        seen.add(s);
        return s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0663_Equal_Tree_Partition _tcSol = new Solution0663_Equal_Tree_Partition();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,10,10,null,null,2,3]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 10, 10, null, null, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkEqualTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,2,10,null,null,2,20]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 10, null, null, 2, 20});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkEqualTree(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}