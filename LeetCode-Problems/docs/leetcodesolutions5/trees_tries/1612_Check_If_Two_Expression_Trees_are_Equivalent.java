/**
 * Definition for a binary tree node.
 * class Node {
 *     char val;
 *     Node left;
 *     Node right;
 *     Node() {this.val = ' ';}
 *     Node(char val) { this.val = val; }
 *     Node(char val, Node left, Node right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import util.*;

class Solution1612_Check_If_Two_Expression_Trees_are_Equivalent {
    private int[] cnt = new int[26];

    public boolean checkEquivalence(Node root1, Node root2) {
        dfs(root1, 1);
        dfs(root2, -1);
        for (int x : cnt) {
            if (x != 0) {
                return false;
            }
        }
        return true;
    }

    private void dfs(Node root, int v) {
        if (root == null) {
            return;
        }
        if (root.val != '+') {
            cnt[root.val - 'a'] += v;
        }
        dfs(root.left, v);
        dfs(root.right, v);
    }

    // ===== Generated test cases (fallback runner: unsupported types (boolean checkEquivalence(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1612_Check_If_Two_Expression_Trees_are_Equivalent (unsupported types (boolean checkEquivalence(...)))");
        try {
            Solution1612_Check_If_Two_Expression_Trees_are_Equivalent _tcSol = new Solution1612_Check_If_Two_Expression_Trees_are_Equivalent();
            Object _res = _tcSol.checkEquivalence(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}