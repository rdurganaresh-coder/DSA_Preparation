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

class Solution2807_Insert_Greatest_Common_Divisors_in_Linked_List {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        for (ListNode pre = head, cur = head.next; cur != null; cur = cur.next) {
            int x = gcd(pre.val, cur.val);
            pre.next = new ListNode(x, cur);
            pre = cur;
        }
        return head;
    }

    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2807_Insert_Greatest_Common_Divisors_in_Linked_List _tcSol = new Solution2807_Insert_Greatest_Common_Divisors_in_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [18,6,10,3]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{18, 6, 10, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.insertGreatestCommonDivisors(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[18,6,6,2,10,1,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [7]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{7});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.insertGreatestCommonDivisors(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7]");
        System.out.println();
    }
}