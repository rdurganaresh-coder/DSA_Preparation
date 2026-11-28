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


class Solution0021_Merge_Two_Sorted_Lists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        if (list1.val <= list2.val) {
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoLists(list1, list2.next);
            return list2;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0021_Merge_Two_Sorted_Lists _tcSol = new Solution0021_Merge_Two_Sorted_Lists();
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