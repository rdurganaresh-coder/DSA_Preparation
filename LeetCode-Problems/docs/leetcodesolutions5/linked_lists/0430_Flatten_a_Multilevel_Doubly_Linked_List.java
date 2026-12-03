/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution0430_Flatten_a_Multilevel_Doubly_Linked_List {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }
        Node dummy = new Node();
        dummy.next = head;
        preorder(dummy, head);
        dummy.next.prev = null;
        return dummy.next;
    }

    private Node preorder(Node pre, Node cur) {
        if (cur == null) {
            return pre;
        }
        cur.prev = pre;
        pre.next = cur;

        Node t = cur.next;
        Node tail = preorder(cur, cur.child);
        cur.child = null;
        return preorder(tail, t);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0430_Flatten_a_Multilevel_Doubly_Linked_List _tcSol = new Solution0430_Flatten_a_Multilevel_Doubly_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{1, 2, 3, 4, 5, 6, null, null, null, 7, 8, 9, 10, null, null, 11, 12});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.flatten(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,7,8,11,12,9,10,4,5,6]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,2,null,3]");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{1, 2, null, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.flatten(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = []");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.flatten(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}