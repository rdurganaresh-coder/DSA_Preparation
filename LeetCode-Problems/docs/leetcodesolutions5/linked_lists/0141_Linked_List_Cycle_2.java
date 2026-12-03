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

class Solution0141_Linked_List_Cycle_2 {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (fallback runner: unsupported types (boolean hasCycle(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0141_Linked_List_Cycle_2 (unsupported types (boolean hasCycle(...)))");
        try {
            Solution0141_Linked_List_Cycle_2 _tcSol = new Solution0141_Linked_List_Cycle_2();
            Object _res = _tcSol.hasCycle(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}