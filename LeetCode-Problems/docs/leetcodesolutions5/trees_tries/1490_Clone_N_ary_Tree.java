/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public List<Node> children;


    public Node() {
        children = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        children = new ArrayList<Node>();
    }

    public Node(int _val,ArrayList<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution1490_Clone_N_ary_Tree {
    public Node cloneTree(Node root) {
        if (root == null) {
            return null;
        }
        ArrayList<Node> children = new ArrayList<>();
        for (Node child : root.children) {
            children.add(cloneTree(child));
        }
        return new Node(root.val, children);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1490_Clone_N_ary_Tree _tcSol = new Solution1490_Clone_N_ary_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,3,2,4,null,5,6]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{1, null, 3, 2, 4, null, 5, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.cloneTree(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,3,2,4,null,5,6]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.cloneTree(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]");
        System.out.println();
    }
}