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

class Solution0988_Smallest_String_Starting_From_Leaf {
    private StringBuilder path;
    private String ans;

    public String smallestFromLeaf(TreeNode root) {
        path = new StringBuilder();
        ans = String.valueOf((char) ('z' + 1));
        dfs(root, path);
        return ans;
    }

    private void dfs(TreeNode root, StringBuilder path) {
        if (root != null) {
            path.append((char) ('a' + root.val));
            if (root.left == null && root.right == null) {
                String t = path.reverse().toString();
                if (t.compareTo(ans) < 0) {
                    ans = t;
                }
                path.reverse();
            }
            dfs(root.left, path);
            dfs(root.right, path);
            path.deleteCharAt(path.length() - 1);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0988_Smallest_String_Starting_From_Leaf _tcSol = new Solution0988_Smallest_String_Starting_From_Leaf();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [0,1,2,3,4,3,4]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{0, 1, 2, 3, 4, 3, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestFromLeaf(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"dba\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [25,1,3,1,3,0,2]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{25, 1, 3, 1, 3, 0, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestFromLeaf(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"adz\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [2,2,1,null,1,0,null,0]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 2, 1, null, 1, 0, null, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestFromLeaf(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abc\"");
        System.out.println();
    }
}