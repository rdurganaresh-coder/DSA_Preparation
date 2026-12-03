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

class Solution0142_Linked_List_Cycle_II {
    public ListNode detectCycle(ListNode head) {
        ListNode fast = head, slow = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode ans = head;
                while (ans != slow) {
                    ans = ans.next;
                    slow = slow.next;
                }
                return ans;
            }
        }
        return null;
    }

    // ===== Generated test cases (fallback runner: unsupported types (ListNode detectCycle(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0142_Linked_List_Cycle_II (unsupported types (ListNode detectCycle(...)))");
        try {
            Solution0142_Linked_List_Cycle_II _tcSol = new Solution0142_Linked_List_Cycle_II();
            Object _res = _tcSol.detectCycle(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}