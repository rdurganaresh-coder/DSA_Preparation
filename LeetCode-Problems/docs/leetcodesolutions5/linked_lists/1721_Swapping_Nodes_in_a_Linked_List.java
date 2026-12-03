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

class Solution1721_Swapping_Nodes_in_a_Linked_List {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode fast = head;
        while (--k > 0) {
            fast = fast.next;
        }
        ListNode p = fast;
        ListNode slow = head;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        ListNode q = slow;
        int t = p.val;
        p.val = q.val;
        q.val = t;
        return head;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1721_Swapping_Nodes_in_a_Linked_List _tcSol = new Solution1721_Swapping_Nodes_in_a_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4,5], k = 2");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5});
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.swapNodes(head, k))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,4,3,2,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [7,9,6,6,7,8,3,0,9,5], k = 5");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{7, 9, 6, 6, 7, 8, 3, 0, 9, 5});
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.swapNodes(head, k))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,9,6,6,8,7,3,0,9,5]");
        System.out.println();
    }
}