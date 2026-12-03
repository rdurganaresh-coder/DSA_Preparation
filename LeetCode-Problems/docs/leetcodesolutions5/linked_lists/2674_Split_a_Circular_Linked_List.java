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

class Solution2674_Split_a_Circular_Linked_List {
    public ListNode[] splitCircularLinkedList(ListNode list) {
        ListNode a = list, b = list;
        while (b.next != list && b.next.next != list) {
            a = a.next;
            b = b.next.next;
        }
        if (b.next != list) {
            b = b.next;
        }
        ListNode list2 = a.next;
        b.next = list2;
        a.next = list;
        return new ListNode[] {list, list2};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2674_Split_a_Circular_Linked_List _tcSol = new Solution2674_Split_a_Circular_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,5,7]");
        try {
            ListNode list = LeetCodeUtils.listNode(new int[]{1, 5, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitCircularLinkedList(list)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,5],[7]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,6,1,5]");
        try {
            ListNode list = LeetCodeUtils.listNode(new int[]{2, 6, 1, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitCircularLinkedList(list)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[2,6],[1,5]]");
        System.out.println();
    }
}