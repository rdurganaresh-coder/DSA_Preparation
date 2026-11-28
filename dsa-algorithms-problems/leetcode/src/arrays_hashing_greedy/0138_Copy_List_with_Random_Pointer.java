package arrays_hashing_greedy;

import util.LeetCodeUtils;

import util.LeetCodeUtils;
import util.Node;

import java.util.HashMap;
import java.util.Map;

class Solution0138_Copy_List_with_Random_Pointer {
    public Node copyRandomList(Node head) {
        Map<Node, Node> d = new HashMap<>();
        Node dummy = new Node(0);
        Node tail = dummy;
        for (Node cur = head; cur != null; cur = cur.next) {
            Node node = new Node(cur.val);
            tail.next = node;
            tail = node;
            d.put(cur, node);
        }
        for (Node cur = head; cur != null; cur = cur.next) {
            d.get(cur).random = cur.random == null ? null : d.get(cur.random);
        }
        return dummy.next;
    }

    // ===== Generated test cases (fallback runner: unsupported types (Node copyRandomList(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0138_Copy_List_with_Random_Pointer (unsupported types (Node copyRandomList(...)))");
        try {
            Solution0138_Copy_List_with_Random_Pointer _tcSol = new Solution0138_Copy_List_with_Random_Pointer();
            Object _res = _tcSol.copyRandomList(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
