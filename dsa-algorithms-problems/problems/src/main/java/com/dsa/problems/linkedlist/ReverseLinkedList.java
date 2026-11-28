package com.dsa.problems.linkedlist;

import com.dsa.utils.ListNode;

public class ReverseLinkedList {
    public ListNode solve(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
