package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;/*
// Definition for a Node.


class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

import util.Node;

class Solution0117_Populating_Next_Right_Pointers_in_Each_Node_II_2 {
    private Node prev, next;

    public Node connect(Node root) {
        Node node = root;
        while (node != null) {
            prev = null;
            next = null;
            while (node != null) {
                modify(node.left);
                modify(node.right);
                node = node.next;
            }
            node = next;
        }
        return root;
    }

    private void modify(Node curr) {
        if (curr == null) {
            return;
        }
        if (next == null) {
            next = curr;
        }
        if (prev != null) {
            prev.next = curr;
        }
        prev = curr;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0117_Populating_Next_Right_Pointers_in_Each_Node_II_2 _tcSol = new Solution0117_Populating_Next_Right_Pointers_in_Each_Node_II_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = []");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.connect(root))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}