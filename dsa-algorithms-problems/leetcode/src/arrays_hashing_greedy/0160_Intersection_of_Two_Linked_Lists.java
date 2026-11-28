package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;
import util.ListNode;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */


class Solution0160_Intersection_of_Two_Linked_Lists {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }

    // ===== Generated test cases (fallback runner: unsupported types (ListNode getIntersectionNode(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0160_Intersection_of_Two_Linked_Lists (unsupported types (ListNode getIntersectionNode(...)))");
        try {
            Solution0160_Intersection_of_Two_Linked_Lists _tcSol = new Solution0160_Intersection_of_Two_Linked_Lists();
            Object _res = _tcSol.getIntersectionNode(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}