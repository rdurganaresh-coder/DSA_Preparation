/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
import util.*;

class Solution0092_Reverse_Linked_List_II {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head.next == null || left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode pre = dummy;
        for (int i = 0; i < left - 1; ++i) {
            pre = pre.next;
        }
        ListNode p = pre;
        ListNode q = pre.next;
        ListNode cur = q;
        for (int i = 0; i < right - left + 1; ++i) {
            ListNode t = cur.next;
            cur.next = pre;
            pre = cur;
            cur = t;
        }
        p.next = pre;
        q.next = cur;
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0092_Reverse_Linked_List_II _tcSol = new Solution0092_Reverse_Linked_List_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4,5], left = 2, right = 4");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5});
            int left = 2;
            int right = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseBetween(head, left, right))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,4,3,2,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [5], left = 1, right = 1");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{5});
            int left = 1;
            int right = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseBetween(head, left, right))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5]");
        System.out.println();
    }
}