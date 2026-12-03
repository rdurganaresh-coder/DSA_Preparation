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

class Solution0086_Partition_List {
    public ListNode partition(ListNode head, int x) {
        ListNode l = new ListNode();
        ListNode r = new ListNode();
        ListNode tl = l, tr = r;
        for (; head != null; head = head.next) {
            if (head.val < x) {
                tl.next = head;
                tl = tl.next;
            } else {
                tr.next = head;
                tr = tr.next;
            }
        }
        tr.next = null;
        tl.next = r.next;
        return l.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0086_Partition_List _tcSol = new Solution0086_Partition_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,4,3,2,5,2], x = 3");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 4, 3, 2, 5, 2});
            int x = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.partition(head, x))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,2,4,3,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [2,1], x = 2");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{2, 1});
            int x = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.partition(head, x))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2]");
        System.out.println();
    }
}
