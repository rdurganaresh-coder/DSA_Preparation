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


class Solution1669_Merge_In_Between_Linked_Lists {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode p = list1, q = list1;
        while (--a > 0) {
            p = p.next;
        }
        while (b-- > 0) {
            q = q.next;
        }
        p.next = list2;
        while (p.next != null) {
            p = p.next;
        }
        p.next = q.next;
        q.next = null;
        return list1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1669_Merge_In_Between_Linked_Lists _tcSol = new Solution1669_Merge_In_Between_Linked_Lists();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "list1 = [10,1,13,6,9,5], a = 3, b = 4, list2 = [1000000,1000001,1000002]");
        try {
            ListNode list1 = LeetCodeUtils.listNode(new int[]{10, 1, 13, 6, 9, 5});
            int a = 3;
            int b = 4;
            ListNode list2 = LeetCodeUtils.listNode(new int[]{1000000, 1000001, 1000002});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeInBetween(list1, a, b, list2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[10,1,13,1000000,1000001,1000002,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "list1 = [0,1,2,3,4,5,6], a = 2, b = 5, list2 = [1000000,1000001,1000002,1000003,1000004]");
        try {
            ListNode list1 = LeetCodeUtils.listNode(new int[]{0, 1, 2, 3, 4, 5, 6});
            int a = 2;
            int b = 5;
            ListNode list2 = LeetCodeUtils.listNode(new int[]{1000000, 1000001, 1000002, 1000003, 1000004});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeInBetween(list1, a, b, list2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,1000000,1000001,1000002,1000003,1000004,6]");
        System.out.println();
    }
}