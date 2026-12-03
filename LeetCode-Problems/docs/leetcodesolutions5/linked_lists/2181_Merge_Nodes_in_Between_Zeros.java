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

class Solution2181_Merge_Nodes_in_Between_Zeros {
    public ListNode mergeNodes(ListNode head) {
        ListNode dummy = new ListNode();
        int s = 0;
        ListNode tail = dummy;
        for (ListNode cur = head.next; cur != null; cur = cur.next) {
            if (cur.val != 0) {
                s += cur.val;
            } else {
                tail.next = new ListNode(s);
                tail = tail.next;
                s = 0;
            }
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2181_Merge_Nodes_in_Between_Zeros _tcSol = new Solution2181_Merge_Nodes_in_Between_Zeros();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [0,3,1,0,4,5,2,0]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 3, 1, 0, 4, 5, 2, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeNodes(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,11]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [0,1,0,3,0,2,2,0]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 1, 0, 3, 0, 2, 2, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeNodes(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3,4]");
        System.out.println();
    }
}