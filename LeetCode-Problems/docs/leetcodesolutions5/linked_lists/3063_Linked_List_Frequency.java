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

class Solution3063_Linked_List_Frequency {
    public ListNode frequenciesOfElements(ListNode head) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (; head != null; head = head.next) {
            cnt.merge(head.val, 1, Integer::sum);
        }
        ListNode dummy = new ListNode();
        for (int val : cnt.values()) {
            dummy.next = new ListNode(val, dummy.next);
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3063_Linked_List_Frequency _tcSol = new Solution3063_Linked_List_Frequency();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,1,2,1,2,3]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 1, 2, 1, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.frequenciesOfElements(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,1,2,2,2]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 1, 2, 2, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.frequenciesOfElements(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [6,5,4,3,2,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{6, 5, 4, 3, 2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.frequenciesOfElements(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,1,1,1,1]");
        System.out.println();
    }
}