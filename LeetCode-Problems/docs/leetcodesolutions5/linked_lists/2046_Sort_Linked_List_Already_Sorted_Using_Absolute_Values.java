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

class Solution2046_Sort_Linked_List_Already_Sorted_Using_Absolute_Values {
    public ListNode sortLinkedList(ListNode head) {
        ListNode prev = head, curr = head.next;
        while (curr != null) {
            if (curr.val < 0) {
                ListNode t = curr.next;
                prev.next = t;
                curr.next = head;
                head = curr;
                curr = t;
            } else {
                prev = curr;
                curr = curr.next;
            }
        }
        return head;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2046_Sort_Linked_List_Already_Sorted_Using_Absolute_Values _tcSol = new Solution2046_Sort_Linked_List_Already_Sorted_Using_Absolute_Values();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [0,2,-5,5,10,-10]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 2, -5, 5, 10, -10});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.sortLinkedList(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-10,-5,0,2,5,10]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [0,1,2]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.sortLinkedList(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.sortLinkedList(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();
    }
}