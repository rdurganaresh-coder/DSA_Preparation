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

class Solution1836_Remove_Duplicates_From_an_Unsorted_Linked_List {
    public ListNode deleteDuplicatesUnsorted(ListNode head) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            cnt.put(cur.val, cnt.getOrDefault(cur.val, 0) + 1);
        }
        ListNode dummy = new ListNode(0, head);
        for (ListNode pre = dummy, cur = head; cur != null; cur = cur.next) {
            if (cnt.get(cur.val) > 1) {
                pre.next = cur.next;
            } else {
                pre = cur;
            }
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1836_Remove_Duplicates_From_an_Unsorted_Linked_List _tcSol = new Solution1836_Remove_Duplicates_From_an_Unsorted_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,2]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteDuplicatesUnsorted(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [2,1,1,2]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{2, 1, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteDuplicatesUnsorted(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [3,2,2,1,3,2,4]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{3, 2, 2, 1, 3, 2, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteDuplicatesUnsorted(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,4]");
        System.out.println();
    }
}