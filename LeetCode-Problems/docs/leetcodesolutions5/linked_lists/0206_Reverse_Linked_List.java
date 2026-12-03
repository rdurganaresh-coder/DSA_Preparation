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

class Solution0206_Reverse_Linked_List {
    public ListNode reverseList(ListNode head) {
        ListNode dummy = new ListNode();
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = dummy.next;
            dummy.next = curr;
            curr = next;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0206_Reverse_Linked_List _tcSol = new Solution0206_Reverse_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4,5]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseList(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,4,3,2,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,2]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseList(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = []");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseList(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}