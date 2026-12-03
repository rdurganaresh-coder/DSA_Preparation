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

class Solution1612_Check_If_Two_Expression_Trees_are_Equivalent_2 {
    public boolean checkEquivalence(Node root1, Node root2) {
        int[] cnt1 = dfs(root1);
        int[] cnt2 = dfs(root2);
        for (int i = 0; i < 26; ++i) {
            if (cnt1[i] != cnt2[i]) {
                return false;
            }
        }
        return true;
    }

    private int[] dfs(Node root) {
        int[] cnt = new int[26];
        if (root == null) {
            return cnt;
        }
        if (root.val == '+' || root.val == '-') {
            int[] l = dfs(root.left);
            int[] r = dfs(root.right);
            int k = root.val == '+' ? 1 : -1;
            for (int i = 0; i < 26; ++i) {
                cnt[i] += l[i] + r[i] * k;
            }
        } else {
            cnt[root.val - 'a']++;
        }
        return cnt;
    }

    // ===== Generated test cases (fallback runner: unsupported types (boolean checkEquivalence(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1612_Check_If_Two_Expression_Trees_are_Equivalent_2 (unsupported types (boolean checkEquivalence(...)))");
        try {
            Solution1612_Check_If_Two_Expression_Trees_are_Equivalent_2 _tcSol = new Solution1612_Check_If_Two_Expression_Trees_are_Equivalent_2();
            Object _res = _tcSol.checkEquivalence(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}