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

class Solution1474_Delete_N_Nodes_After_M_Nodes_of_a_Linked_List {
    public ListNode deleteNodes(ListNode head, int m, int n) {
        ListNode pre = head;
        while (pre != null) {
            for (int i = 0; i < m - 1 && pre != null; ++i) {
                pre = pre.next;
            }
            if (pre == null) {
                return head;
            }
            ListNode cur = pre;
            for (int i = 0; i < n && cur != null; ++i) {
                cur = cur.next;
            }
            pre.next = cur == null ? null : cur.next;
            pre = pre.next;
        }
        return head;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1474_Delete_N_Nodes_After_M_Nodes_of_a_Linked_List _tcSol = new Solution1474_Delete_N_Nodes_After_M_Nodes_of_a_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4,5,6,7,8,9,10,11,12,13], m = 2, n = 3");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13});
            int m = 2;
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteNodes(head, m, n))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,6,7,11,12]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,2,3,4,5,6,7,8,9,10,11], m = 1, n = 3");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11});
            int m = 1;
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.deleteNodes(head, m, n))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,5,9]");
        System.out.println();
    }
}