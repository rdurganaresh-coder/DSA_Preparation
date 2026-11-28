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


class Solution0002_Add_Two_Numbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        int carry = 0;
        ListNode cur = dummy;
        while (l1 != null || l2 != null || carry != 0) {
            int s = (l1 == null ? 0 : l1.val) + (l2 == null ? 0 : l2.val) + carry;
            carry = s / 10;
            cur.next = new ListNode(s % 10);
            cur = cur.next;
            l1 = l1 == null ? null : l1.next;
            l2 = l2 == null ? null : l2.next;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0002_Add_Two_Numbers _tcSol = new Solution0002_Add_Two_Numbers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "l1 = [2,4,3], l2 = [5,6,4]");
        try {
            ListNode l1 = LeetCodeUtils.listNode(new int[]{2, 4, 3});
            ListNode l2 = LeetCodeUtils.listNode(new int[]{5, 6, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.addTwoNumbers(l1, l2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,0,8]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "l1 = [0], l2 = [0]");
        try {
            ListNode l1 = LeetCodeUtils.listNode(new int[]{0});
            ListNode l2 = LeetCodeUtils.listNode(new int[]{0});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.addTwoNumbers(l1, l2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]");
        try {
            ListNode l1 = LeetCodeUtils.listNode(new int[]{9, 9, 9, 9, 9, 9, 9});
            ListNode l2 = LeetCodeUtils.listNode(new int[]{9, 9, 9, 9});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.addTwoNumbers(l1, l2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[8,9,9,9,0,0,0,1]");
        System.out.println();
    }
}