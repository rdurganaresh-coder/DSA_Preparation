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

class Solution2095_Delete_the_Middle_Node_of_a_Linked_List {
    public ListNode deleteMiddle(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode slow = dummy, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2095_Delete_the_Middle_Node_of_a_Linked_List _tcSol = new Solution2095_Delete_the_Middle_Node_of_a_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,3,4,7,1,2,6]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 3, 4, 7, 1, 2, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteMiddle(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3,4,1,2,6]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,2,3,4]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteMiddle(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,4]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [2,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteMiddle(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2]");
        System.out.println();
    }
}