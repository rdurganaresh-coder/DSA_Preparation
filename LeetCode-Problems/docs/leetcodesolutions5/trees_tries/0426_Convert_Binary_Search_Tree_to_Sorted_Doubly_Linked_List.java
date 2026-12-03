/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public Node left;
    public Node right;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val,Node _left,Node _right) {
        val = _val;
        left = _left;
        right = _right;
    }
};
*/

class Solution0426_Convert_Binary_Search_Tree_to_Sorted_Doubly_Linked_List {
    private Node prev;
    private Node head;

    public Node treeToDoublyList(Node root) {
        if (root == null) {
            return null;
        }
        prev = null;
        head = null;
        dfs(root);
        prev.right = head;
        head.left = prev;
        return head;
    }

    private void dfs(Node root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        if (prev != null) {
            prev.right = root;
            root.left = prev;
        } else {
            head = root;
        }
        prev = root;
        dfs(root.right);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0426_Convert_Binary_Search_Tree_to_Sorted_Doubly_Linked_List _tcSol = new Solution0426_Convert_Binary_Search_Tree_to_Sorted_Doubly_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,5,1,3]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{4, 2, 5, 1, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.treeToDoublyList(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,1,3]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{2, 1, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.treeToDoublyList(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3]");
        System.out.println();
    }
}