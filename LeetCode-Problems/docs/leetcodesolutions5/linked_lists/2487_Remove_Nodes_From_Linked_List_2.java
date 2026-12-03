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
import util.*;

class Solution2487_Remove_Nodes_From_Linked_List_2 {
    public ListNode removeNodes(ListNode head) {
        ListNode dummy = new ListNode(1 << 30, head);
        Deque<ListNode> stk = new ArrayDeque<>();
        stk.offerLast(dummy);
        for (ListNode cur = head; cur != null; cur = cur.next) {
            while (stk.peekLast().val < cur.val) {
                stk.pollLast();
            }
            stk.peekLast().next = cur;
            stk.offerLast(cur);
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2487_Remove_Nodes_From_Linked_List_2 _tcSol = new Solution2487_Remove_Nodes_From_Linked_List_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [5,2,13,3,8]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{5, 2, 13, 3, 8});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.removeNodes(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[13,8]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,1,1,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 1, 1, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.removeNodes(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,1,1]");
        System.out.println();
    }
}