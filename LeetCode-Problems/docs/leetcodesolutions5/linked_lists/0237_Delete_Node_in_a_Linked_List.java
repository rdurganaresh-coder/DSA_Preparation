/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
import util.*;

class Solution0237_Delete_Node_in_a_Linked_List {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }

    // ===== Generated test cases (fallback runner: unsupported types (void deleteNode(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0237_Delete_Node_in_a_Linked_List (unsupported types (void deleteNode(...)))");
        try {
            Solution0237_Delete_Node_in_a_Linked_List _tcSol = new Solution0237_Delete_Node_in_a_Linked_List();
            _tcSol.deleteNode(null);
            System.out.println("  Output  : (void completed)");
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}