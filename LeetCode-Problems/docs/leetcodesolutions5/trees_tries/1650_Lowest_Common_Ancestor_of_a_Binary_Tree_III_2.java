/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public Node left;
    public Node right;
    public Node parent;
};
*/

class Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III_2 {
    public Node lowestCommonAncestor(Node p, Node q) {
        Node a = p, b = q;
        while (a != b) {
            a = a.parent == null ? q : a.parent;
            b = b.parent == null ? p : b.parent;
        }
        return a;
    }

    // ===== Generated test cases (fallback runner: unsupported types (Node lowestCommonAncestor(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III_2 (unsupported types (Node lowestCommonAncestor(...)))");
        try {
            Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III_2 _tcSol = new Solution1650_Lowest_Common_Ancestor_of_a_Binary_Tree_III_2();
            Object _res = _tcSol.lowestCommonAncestor(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}