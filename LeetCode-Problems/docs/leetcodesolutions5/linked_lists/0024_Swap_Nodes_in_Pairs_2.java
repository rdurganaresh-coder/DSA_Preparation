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

class Solution0024_Swap_Nodes_in_Pairs_2 {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode pre = dummy;
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            ListNode t = cur.next;
            cur.next = t.next;
            t.next = cur;
            pre.next = t;
            pre = cur;
            cur = cur.next;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0024_Swap_Nodes_in_Pairs_2 _tcSol = new Solution0024_Swap_Nodes_in_Pairs_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.swapPairs(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,1,4,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = []");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.swapPairs(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.swapPairs(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();

        System.out.println("Test 4");
        System.out.println("  Input   : " + "head = [1,2,3]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.swapPairs(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,1,3]");
        System.out.println();
    }
}