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

class Solution0203_Remove_Linked_List_Elements {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(-1, head);
        ListNode pre = dummy;
        while (pre.next != null) {
            if (pre.next.val != val)
                pre = pre.next;
            else
                pre.next = pre.next.next;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0203_Remove_Linked_List_Elements _tcSol = new Solution0203_Remove_Linked_List_Elements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,6,3,4,5,6], val = 6");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 6, 3, 4, 5, 6});
            int val = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.removeElements(head, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [], val = 1");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{});
            int val = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.removeElements(head, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [7,7,7,7], val = 7");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{7, 7, 7, 7});
            int val = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.removeElements(head, val))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}