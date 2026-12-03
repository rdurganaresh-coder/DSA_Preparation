/*
// Definition for a Node.
import util.*;

class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution0138_Copy_List_with_Random_Pointer_2 {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        Node cur = head;
        while (cur != null) {
            Node node = new Node(cur.val);
            node.next = cur.next;
            cur.next = node;
            cur = node.next;
        }
        cur = head;
        while (cur != null) {
            cur.next.random = cur.random == null ? null : cur.random.next;
            cur = cur.next.next;
        }
        cur = head;
        Node ans = head.next;
        while (cur.next != null) {
            Node node = cur.next;
            cur.next = node.next;
            cur = node;
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (Node copyRandomList(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0138_Copy_List_with_Random_Pointer_2 (unsupported types (Node copyRandomList(...)))");
        try {
            Solution0138_Copy_List_with_Random_Pointer_2 _tcSol = new Solution0138_Copy_List_with_Random_Pointer_2();
            Object _res = _tcSol.copyRandomList(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
