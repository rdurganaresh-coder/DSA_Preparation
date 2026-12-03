/**
 * Definition for a rope tree node.
 * class RopeTreeNode {
 *     int len;
 *     String val;
 *     RopeTreeNode left;
 *     RopeTreeNode right;
 *     RopeTreeNode() {}
 *     RopeTreeNode(String val) {
 *         this.len = 0;
 *         this.val = val;
 *     }
 *     RopeTreeNode(int len) {
 *         this.len = len;
 *         this.val = "";
 *     }
 *     RopeTreeNode(int len, TreeNode left, TreeNode right) {
 *         this.len = len;
 *         this.val = "";
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import util.*;

class Solution2689_Extract_Kth_Character_From_The_Rope_Tree {
    public char getKthCharacter(RopeTreeNode root, int k) {
        return dfs(root).charAt(k - 1);
    }

    private String dfs(RopeTreeNode root) {
        if (root == null) {
            return "";
        }
        if (root.val.length() > 0) {
            return root.val;
        }
        String left = dfs(root.left);
        String right = dfs(root.right);
        return left + right;
    }

    // ===== Generated test cases (fallback runner: unsupported types (char getKthCharacter(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution2689_Extract_Kth_Character_From_The_Rope_Tree (unsupported types (char getKthCharacter(...)))");
        try {
            Solution2689_Extract_Kth_Character_From_The_Rope_Tree _tcSol = new Solution2689_Extract_Kth_Character_From_The_Rope_Tree();
            Object _res = _tcSol.getKthCharacter(null, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}