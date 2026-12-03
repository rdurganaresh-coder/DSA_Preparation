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

class Solution2487_Remove_Nodes_From_Linked_List {
    public ListNode removeNodes(ListNode head) {
        List<Integer> nums = new ArrayList<>();
        while (head != null) {
            nums.add(head.val);
            head = head.next;
        }
        Deque<Integer> stk = new ArrayDeque<>();
        for (int v : nums) {
            while (!stk.isEmpty() && stk.peekLast() < v) {
                stk.pollLast();
            }
            stk.offerLast(v);
        }
        ListNode dummy = new ListNode();
        head = dummy;
        while (!stk.isEmpty()) {
            head.next = new ListNode(stk.pollFirst());
            head = head.next;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2487_Remove_Nodes_From_Linked_List _tcSol = new Solution2487_Remove_Nodes_From_Linked_List();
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