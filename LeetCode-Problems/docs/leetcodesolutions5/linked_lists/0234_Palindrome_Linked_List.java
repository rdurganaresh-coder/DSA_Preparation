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

class Solution0234_Palindrome_Linked_List {
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode cur = slow.next;
        slow.next = null;
        ListNode pre = null;
        while (cur != null) {
            ListNode t = cur.next;
            cur.next = pre;
            pre = cur;
            cur = t;
        }
        while (pre != null) {
            if (pre.val != head.val) {
                return false;
            }
            pre = pre.next;
            head = head.next;
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0234_Palindrome_Linked_List _tcSol = new Solution0234_Palindrome_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,2,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPalindrome(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,2]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPalindrome(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}