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

class Solution0023_Merge_k_Sorted_Lists {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode head : lists) {
            if (head != null) {
                pq.offer(head);
            }
        }
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            if (node.next != null) {
                pq.offer(node.next);
            }
            cur.next = node;
            cur = cur.next;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0023_Merge_k_Sorted_Lists _tcSol = new Solution0023_Merge_k_Sorted_Lists();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "lists = [[1,4,5],[1,3,4],[2,6]]");
        try {
            ListNode[] lists = new ListNode[]{LeetCodeUtils.listNode(new int[]{1, 4, 5}), LeetCodeUtils.listNode(new int[]{1, 3, 4}), LeetCodeUtils.listNode(new int[]{2, 6})};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeKLists(lists))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,2,3,4,4,5,6]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "lists = []");
        try {
            ListNode[] lists = new ListNode[]{};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeKLists(lists))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "lists = [[]]");
        try {
            ListNode[] lists = new ListNode[]{LeetCodeUtils.listNode(new int[]{})};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.mergeKLists(lists))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}