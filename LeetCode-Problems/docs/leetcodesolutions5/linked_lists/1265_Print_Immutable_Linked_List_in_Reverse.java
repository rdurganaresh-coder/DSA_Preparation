/**
 * // This is the ImmutableListNode's API interface.
 * // You should not implement it, or speculate about its implementation.
 * interface ImmutableListNode {
 *     public void printValue(); // print the value of this node.
 *     public ImmutableListNode getNext(); // return the next node.
 * };
 */

import util.*;

class Solution1265_Print_Immutable_Linked_List_in_Reverse {
    public void printLinkedListInReverse(ImmutableListNode head) {
        if (head != null) {
            printLinkedListInReverse(head.getNext());
            head.printValue();
        }
    }

    // ===== Generated test cases (fallback runner: unsupported types (void printLinkedListInReverse(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1265_Print_Immutable_Linked_List_in_Reverse (unsupported types (void printLinkedListInReverse(...)))");
        try {
            Solution1265_Print_Immutable_Linked_List_in_Reverse _tcSol = new Solution1265_Print_Immutable_Linked_List_in_Reverse();
            _tcSol.printLinkedListInReverse(null);
            System.out.println("  Output  : (void completed)");
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}