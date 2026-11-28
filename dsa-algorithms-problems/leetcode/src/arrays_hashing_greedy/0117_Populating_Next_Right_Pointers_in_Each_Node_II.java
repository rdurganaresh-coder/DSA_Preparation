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

import util.LeetCodeUtils;
import util.Node;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution0117_Populating_Next_Right_Pointers_in_Each_Node_II {
    public Node connect(Node root) {
        if (root == null) {
            return root;
        }
        Deque<Node> q = new ArrayDeque<>();
        q.offerLast(root);
        while (!q.isEmpty()) {
            Node p = null;
            for (int n = q.size(); n > 0; --n) {
                Node node = q.pollFirst();
                if (p != null) {
                    p.next = node;
                }
                p = node;
                if (node.left != null) {
                    q.offerLast(node.left);
                }
                if (node.right != null) {
                    q.offerLast(node.right);
                }
            }
        }
        return root;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0117_Populating_Next_Right_Pointers_in_Each_Node_II _tcSol = new Solution0117_Populating_Next_Right_Pointers_in_Each_Node_II();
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