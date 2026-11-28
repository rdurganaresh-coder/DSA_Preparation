package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.ListNode;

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


class Solution0143_Reorder_List {
    public void reorderList(ListNode head) {
        ListNode fast = head, slow = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode cur = slow.next;
        slow.next = null;

        ListNode pre = null;
        while (cur != null) {
            ListNode t = cur.next;
            cur.next = pre;
            pre = cur;
            cur = t;
        }
        cur = head;

        while (pre != null) {
            ListNode t = pre.next;
            pre.next = cur.next;
            cur.next = pre;
            cur = pre.next;
            pre = t;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0143_Reorder_List _tcSol = new Solution0143_Reorder_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4});
            _tcSol.reorderList(head);
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,4,2,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,2,3,4,5]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5});
            _tcSol.reorderList(head);
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,5,2,4,3]");
        System.out.println();
    }
}