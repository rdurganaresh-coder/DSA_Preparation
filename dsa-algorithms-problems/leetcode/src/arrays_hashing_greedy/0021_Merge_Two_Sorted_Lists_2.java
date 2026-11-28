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


class Solution0021_Merge_Two_Sorted_Lists_2 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        curr.next = list1 == null ? list2 : list1;
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0021_Merge_Two_Sorted_Lists_2 _tcSol = new Solution0021_Merge_Two_Sorted_Lists_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "list1 = [1,2,4], list2 = [1,3,4]");
        try {
            ListNode list1 = LeetCodeUtils.listNode(new int[]{1, 2, 4});
            ListNode list2 = LeetCodeUtils.listNode(new int[]{1, 3, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeTwoLists(list1, list2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,2,3,4,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "list1 = [], list2 = []");
        try {
            ListNode list1 = LeetCodeUtils.listNode(new int[]{});
            ListNode list2 = LeetCodeUtils.listNode(new int[]{});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeTwoLists(list1, list2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "list1 = [], list2 = [0]");
        try {
            ListNode list1 = LeetCodeUtils.listNode(new int[]{});
            ListNode list2 = LeetCodeUtils.listNode(new int[]{0});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeTwoLists(list1, list2))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0]");
        System.out.println();
    }
}