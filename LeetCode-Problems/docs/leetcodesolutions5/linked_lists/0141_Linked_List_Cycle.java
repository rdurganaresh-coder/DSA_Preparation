/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
import util.*;

class Solution0141_Linked_List_Cycle {
    public boolean hasCycle(ListNode head) {
        Set<ListNode> s = new HashSet<>();
        for (; head != null; head = head.next) {
            if (!s.add(head)) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (fallback runner: unsupported types (boolean hasCycle(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0141_Linked_List_Cycle (unsupported types (boolean hasCycle(...)))");
        try {
            Solution0141_Linked_List_Cycle _tcSol = new Solution0141_Linked_List_Cycle();
            Object _res = _tcSol.hasCycle(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}