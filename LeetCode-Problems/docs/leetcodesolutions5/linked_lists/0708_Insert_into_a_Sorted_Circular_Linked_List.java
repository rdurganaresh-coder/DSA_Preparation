/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _next) {
        val = _val;
        next = _next;
    }
};
*/

class Solution0708_Insert_into_a_Sorted_Circular_Linked_List {
    public Node insert(Node head, int insertVal) {
        Node node = new Node(insertVal);
        if (head == null) {
            node.next = node;
            return node;
        }
        Node prev = head, curr = head.next;
        while (curr != head) {
            if ((prev.val <= insertVal && insertVal <= curr.val)
                || (prev.val > curr.val && (insertVal >= prev.val || insertVal <= curr.val))) {
                break;
            }
            prev = curr;
            curr = curr.next;
        }
        prev.next = node;
        node.next = curr;
        return head;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0708_Insert_into_a_Sorted_Circular_Linked_List _tcSol = new Solution0708_Insert_into_a_Sorted_Circular_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [3,4,1], insertVal = 2");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{3, 4, 1});
            int insertVal = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.insert(head, insertVal))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,4,1,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [], insertVal = 1");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{});
            int insertVal = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.insert(head, insertVal))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [1], insertVal = 0");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{1});
            int insertVal = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.naryStr(_tcSol.insert(head, insertVal))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,0]");
        System.out.println();
    }
}