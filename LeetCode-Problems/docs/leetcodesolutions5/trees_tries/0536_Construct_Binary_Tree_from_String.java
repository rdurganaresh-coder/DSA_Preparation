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

class Solution0536_Construct_Binary_Tree_from_String {
    public TreeNode str2tree(String s) {
        return dfs(s);
    }

    private TreeNode dfs(String s) {
        if ("".equals(s)) {
            return null;
        }
        int p = s.indexOf("(");
        if (p == -1) {
            return new TreeNode(Integer.parseInt(s));
        }
        TreeNode root = new TreeNode(Integer.parseInt(s.substring(0, p)));
        int start = p;
        int cnt = 0;
        for (int i = p; i < s.length(); ++i) {
            if (s.charAt(i) == '(') {
                ++cnt;
            } else if (s.charAt(i) == ')') {
                --cnt;
            }
            if (cnt == 0) {
                if (start == p) {
                    root.left = dfs(s.substring(start + 1, i));
                    start = i + 1;
                } else {
                    root.right = dfs(s.substring(start + 1, i));
                }
            }
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0536_Construct_Binary_Tree_from_String _tcSol = new Solution0536_Construct_Binary_Tree_from_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"4(2(3)(1))(6(5))\"");
        try {
            String s = "4(2(3)(1))(6(5))";
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.str2tree(s))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,6,3,1,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"4(2(3)(1))(6(5)(7))\"");
        try {
            String s = "4(2(3)(1))(6(5)(7))";
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.str2tree(s))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,6,3,1,5,7]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"-4(2(3)(1))(6(5)(7))\"");
        try {
            String s = "-4(2(3)(1))(6(5)(7))";
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.str2tree(s))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-4,2,6,3,1,5,7]");
        System.out.println();
    }
}