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


class Solution0061_Rotate_List {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode cur = head;
        int n = 0;
        for (; cur != null; cur = cur.next) {
            n++;
        }
        k %= n;
        if (k == 0) {
            return head;
        }
        ListNode fast = head;
        ListNode slow = head;
        while (k-- > 0) {
            fast = fast.next;
        }
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        ListNode ans = slow.next;
        slow.next = null;
        fast.next = head;
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0061_Rotate_List _tcSol = new Solution0061_Rotate_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4,5], k = 2");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5});
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.rotateRight(head, k))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,5,1,2,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [0,1,2], k = 4");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 1, 2});
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.rotateRight(head, k))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,0,1]");
        System.out.println();
    }
}