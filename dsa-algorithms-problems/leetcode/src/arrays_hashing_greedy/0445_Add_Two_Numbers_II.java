package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.ListNode;

import java.util.ArrayDeque;
import java.util.Deque;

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


class Solution0445_Add_Two_Numbers_II {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Deque<Integer> s1 = new ArrayDeque<>();
        Deque<Integer> s2 = new ArrayDeque<>();
        for (; l1 != null; l1 = l1.next) {
            s1.push(l1.val);
        }
        for (; l2 != null; l2 = l2.next) {
            s2.push(l2.val);
        }
        ListNode dummy = new ListNode();
        int carry = 0;
        while (!s1.isEmpty() || !s2.isEmpty() || carry != 0) {
            int s = (s1.isEmpty() ? 0 : s1.pop()) + (s2.isEmpty() ? 0 : s2.pop()) + carry;
            // ListNode node = new ListNode(s % 10, dummy.next);
            // dummy.next = node;
            dummy.next = new ListNode(s % 10, dummy.next);
            carry = s / 10;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0445_Add_Two_Numbers_II _tcSol = new Solution0445_Add_Two_Numbers_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "l1 = [7,2,4,3], l2 = [5,6,4]");
        try {
            ListNode l1 = LeetCodeUtils.listNode(new int[]{7, 2, 4, 3});
            ListNode l2 = LeetCodeUtils.listNode(new int[]{5, 6, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.addTwoNumbers(l1, l2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,8,0,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "l1 = [2,4,3], l2 = [5,6,4]");
        try {
            ListNode l1 = LeetCodeUtils.listNode(new int[]{2, 4, 3});
            ListNode l2 = LeetCodeUtils.listNode(new int[]{5, 6, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.addTwoNumbers(l1, l2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[8,0,7]");
        System.out.println();

        System.out.println("Test 3");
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
    }
}