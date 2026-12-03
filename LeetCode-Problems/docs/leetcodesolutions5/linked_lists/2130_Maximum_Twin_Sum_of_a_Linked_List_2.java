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

class Solution2130_Maximum_Twin_Sum_of_a_Linked_List_2 {
    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode pa = head;
        ListNode q = slow.next;
        slow.next = null;
        ListNode pb = reverse(q);
        int ans = 0;
        while (pa != null) {
            ans = Math.max(ans, pa.val + pb.val);
            pa = pa.next;
            pb = pb.next;
        }
        return ans;
    }

    private ListNode reverse(ListNode head) {
        ListNode dummy = new ListNode();
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = dummy.next;
            dummy.next = curr;
            curr = next;
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2130_Maximum_Twin_Sum_of_a_Linked_List_2 _tcSol = new Solution2130_Maximum_Twin_Sum_of_a_Linked_List_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [5,4,2,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{5, 4, 2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pairSum(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [4,2,2,3]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{4, 2, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pairSum(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [1,100000]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 100000});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pairSum(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "100001");
        System.out.println();
    }
}